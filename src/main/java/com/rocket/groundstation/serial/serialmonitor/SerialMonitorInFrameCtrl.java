package com.rocket.groundstation.serial.serialmonitor;

import com.rocket.groundstation.telemetry.TelemetryModel;
import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;
import com.fazecast.jSerialComm.SerialPortInvalidPortException;
import com.rocket.groundstation.settings.SettingsModel;
import com.rocket.groundstation.serial.core.read.CantOpenPortException;
import com.rocket.groundstation.serial.core.read.SerialReadService;
import com.rocket.groundstation.util.ConversionUtils;
import com.rocket.groundstation.util.InFrameFixer;
import java.awt.event.ItemEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Arrays;
import javax.swing.SwingUtilities;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;


public class SerialMonitorInFrameCtrl {
    private SerialMonitorInFrame serialMonitorInFrame;
    private SettingsModel settings;
    private SerialReadService<TelemetryModel> srs;
    
    public SerialMonitorInFrameCtrl(SerialMonitorInFrame serialMonitorInFrame,
            SettingsModel settings, SerialReadService<TelemetryModel> srs
    ){
        this.serialMonitorInFrame = serialMonitorInFrame;
        this.settings = settings;
        this.srs = srs;
        
        InFrameFixer.fix(this.serialMonitorInFrame);
        
        updatePortsCb();
        dispatcherSetup();
        addListeners();
    }
    
    public SerialMonitorInFrame getSerialMonitorInFrame(){
        return serialMonitorInFrame;
    }
    
    private void updatePortsCb(){
        SerialPort[] serialPorts = SerialPort.getCommPorts();
        String[] systemPortNames = new String[serialPorts.length];
        int i = 0;
        for(SerialPort serialPort : serialPorts){
            systemPortNames[i] = serialPort.getSystemPortName();
            i++;
        }
        serialMonitorInFrame.updatePortsCb(systemPortNames);
    }
    
    private void dispatcherSetup(){
        srs.getRawDataDispatcher().addDataListener((oldData, newData)->{
            SwingUtilities.invokeLater(()->serialMonitorInFrame.serialTaAppendBytes(newData));
        });
    }
    
    private void addListeners(){
        serialMonitorInFrame.addPortsCbListener(portsCbListener());
        serialMonitorInFrame.addSerialReadTbListener((e)->toggleSerialRead(e));
        serialMonitorInFrame.addAutoScrollTbListener((e)->serialMonitorInFrame.toggleAutoScroll());
        serialMonitorInFrame.addBaudCbListener((e)->updateBaudRate());
        serialMonitorInFrame.addInputTfListener(inputTfListener());
    }   
    
    private void updateBaudRate(){
        if(srs!=null) srs.portSetBaudRate(serialMonitorInFrame.getSelectedBaud());
    }
    
    private void toggleSerialRead(ItemEvent e){
        if(e.getStateChange() == ItemEvent.SELECTED){
            try{
                SerialPort port = SerialPort.getCommPort(serialMonitorInFrame.getSelectedPort());
                port.addDataListener(getSPortDL());
                srs.setPort(port);
                srs.setPortTimeouts(
                        settings.getTimeOutMode(), settings.getReadTimeOut(), settings.getWriteTimeOut()
                );
                updateBaudRate();
                
                srs.setBufferSize(settings.getBufferSize());
                srs.setDecoder(settings.getDecoder());
                
                srs.startSerialRead();
                serialMonitorInFrame.portsCbSetEnabled(false);
                serialMonitorInFrame.serialReadTbSetText("Fechar porta");
            } catch(SerialPortInvalidPortException | IllegalArgumentException ex){
                serialMonitorInFrame.showErrorMsg("Porta não selecionada", "Erro");
            } catch(CantOpenPortException ex){
                serialMonitorInFrame.showErrorMsg("Não se pôde abrir a porta selecionada", "Erro");
            }
        } else{
            srs.closePort();
            serialMonitorInFrame.portsCbSetEnabled(true);
            serialMonitorInFrame.serialReadTbSetText("Abrir porta");
        }
    }
    
    private PopupMenuListener portsCbListener(){
        return new PopupMenuListener(){
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {updatePortsCb();}
            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {}
        };
    }
    
    private KeyListener inputTfListener(){
        return new KeyListener(){
            @Override public void keyTyped(KeyEvent e) {}

            @Override public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()!=KeyEvent.VK_ENTER) return;
                
                byte[] bytes = {};
                switch (serialMonitorInFrame.endCharCbGetSelectedIndex()){
                    case 0 -> {
                        bytes = serialMonitorInFrame.inputTfGetText().getBytes();
                        bytes = Arrays.copyOf(bytes, bytes.length+1);
                        bytes[bytes.length-1] = '\n';
                    }
                    case 1 -> bytes = serialMonitorInFrame.inputTfGetText().getBytes();
                    case 2 ->{
                        try{
                            bytes = ConversionUtils.hexToBytes(serialMonitorInFrame.inputTfGetText());
                        } catch(NumberFormatException ex){
                            serialMonitorInFrame.showErrorMsg("Utilize somente hexadecimais:\n(0-F)", "Erro");
                        } catch(IllegalArgumentException ex){
                            serialMonitorInFrame.showErrorMsg(ex.getMessage(), "Erro");
                        }
                    }
                    case 3->{
                        try{
                            bytes = ConversionUtils.decimalToBytes(serialMonitorInFrame.inputTfGetText());
                        } catch(NumberFormatException ex){
                            serialMonitorInFrame.showErrorMsg("Utilize somente decimais", "Erro");
                        } catch(IllegalArgumentException ex){
                            serialMonitorInFrame.showErrorMsg(ex.getMessage(), "Erro");
                        }
                    }
                }
                
                if(!srs.serialWrite(bytes, serialMonitorInFrame.delaySpGetValue())){
                    serialMonitorInFrame.showErrorMsg("Nenhuma porta aberta", "Erro");
                } else{
                    serialMonitorInFrame.serialInputTaAppendBytes(bytes);
                }
            }

            @Override public void keyReleased(KeyEvent e) {}
        };
    }

    private SerialPortDataListener getSPortDL(){
        return new SerialPortDataListener(){
                @Override public int getListeningEvents() {
                    return SerialPort.LISTENING_EVENT_PORT_DISCONNECTED;
                }
                @Override public void serialEvent(SerialPortEvent event) {
                    if(event.getEventType()==SerialPort.LISTENING_EVENT_PORT_DISCONNECTED)
                        serialMonitorInFrame.serialReadTbSetSelected(false);
                }
            };
    }
}
