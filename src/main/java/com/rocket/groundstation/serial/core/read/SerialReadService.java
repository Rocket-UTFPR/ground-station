package com.rocket.groundstation.serial.core.read;

import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;
import com.rocket.groundstation.serial.core.dispatch.*;
import com.rocket.groundstation.serial.core.consume.*;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;


public class SerialReadService<T> {
    private ExecutorService es;
    
    private final LinkedBlockingQueue<byte[]> rawDataQueue;
    private final LinkedBlockingQueue<byte[]> decodedDataQueue;
    private DataDispatcher<byte[]> rawDataDispatcher;
    private DataDispatcher<T> decodedDataDispatcher;
    private SerialDataDecoder<T> decoder;
    
    private SerialPort port;
    private volatile boolean reading;
    private int bufferSize;
    
    
    public SerialReadService(){
        rawDataQueue = new LinkedBlockingQueue<>();
        decodedDataQueue = new LinkedBlockingQueue<>();
        rawDataDispatcher = new DataDispatchService<>();
        decodedDataDispatcher = new DataDispatchService<>();
        port = null;
        reading = false;
        bufferSize = 0;
    }
    
    public DataDispatcher<byte[]> getRawDataDispatcher() {
        return rawDataDispatcher;
    }

    public DataDispatcher<T> getDecodedDataDispatcher() {
        return decodedDataDispatcher;
    }
    
    public void setRawDataDispatcher(DataDispatcher<byte[]> rawDataDispatcher) {
        this.rawDataDispatcher = rawDataDispatcher;
    }

    public void setDecodedDataDispatcher(DataDispatcher<T> decodedDataDispatcher) {
        this.decodedDataDispatcher = decodedDataDispatcher;
    }

    public void setDecoder(SerialDataDecoder<T> decoder) {
        this.decoder = decoder;
    }

    public synchronized boolean setPort(SerialPort port) {
        if(reading) return false;
        
        port.addDataListener(new SerialPortDataListener(){
                    @Override public int getListeningEvents() {
                        return SerialPort.LISTENING_EVENT_PORT_DISCONNECTED;
                    }
                    @Override public void serialEvent(SerialPortEvent event) {
                        if(event.getEventType()==SerialPort.LISTENING_EVENT_PORT_DISCONNECTED)
                            closePort();
                    }
        });
        this.port = port;
        return true;
    }
    
    public void setPortTimeouts(int timeOutMode, int readTimeOut, int writeTimeout) {
        if(port!=null) port.setComPortTimeouts(timeOutMode, readTimeOut, writeTimeout);
    }
    
    public void portSetBaudRate(int baud){
        if(port!=null) port.setBaudRate(baud);
    }

    public void setBufferSize(int bufferSize) {
        this.bufferSize = bufferSize;
    }
    
    public synchronized void startSerialRead() throws IllegalArgumentException, CantOpenPortException{
        if(reading) return;
        if(es!=null) if(!es.isShutdown()) return;
        
        if(port==null) throw new IllegalArgumentException("port can't be null");
        if(rawDataDispatcher==null) throw new IllegalArgumentException("rawDataDispatcher can't be null");
        
        if(!port.openPort()) throw new CantOpenPortException();
        port.closePort();
        
        if(decodedDataDispatcher!=null && decoder!=null){
            es = Executors.newFixedThreadPool(3);
            es.submit(new DataQueueConsumer<>(rawDataQueue, rawDataDispatcher));
            es.submit(new DataQueueConsumer<>(decodedDataQueue, decodedDataDispatcher, decoder));
            es.submit(new SerialReader(rawDataQueue, decodedDataQueue, port, bufferSize));
        } else{
            es = Executors.newFixedThreadPool(2);
            es.submit(new DataQueueConsumer<>(rawDataQueue, rawDataDispatcher));
            es.submit(new SerialReader(rawDataQueue, decodedDataQueue, port, bufferSize));
        }
        
        reading = true;
    }
    
    public synchronized void closePort(){
        if(es!=null) es.shutdownNow();
        if(port!=null) port.closePort();
        reading = false;
    }
    
    public synchronized boolean openPort(){
        return port.openPort();
    }
    
    public synchronized boolean serialWrite(byte[] bytes, int delay){
        if(bytes==null) return false;
        if(port==null || !port.isOpen()) return false;
        
        SerialPort writePort = port;
        
        byte[] buffer = Arrays.copyOf(bytes, bytes.length);
        
        new Thread(()->{
            
            if(delay>0) 
                try { TimeUnit.MILLISECONDS.sleep(delay); } catch(InterruptedException ex){}
            
            writePort.writeBytes(buffer, buffer.length, 0);
            
        }).start();
        
        return true;
    }
}
