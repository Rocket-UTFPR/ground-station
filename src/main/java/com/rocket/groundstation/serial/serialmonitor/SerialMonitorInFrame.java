package com.rocket.groundstation.serial.serialmonitor;

import java.awt.event.ActionListener;
import java.awt.event.ItemListener;
import javax.swing.JOptionPane;
import javax.swing.event.PopupMenuListener;
import javax.swing.text.DefaultCaret;


public class SerialMonitorInFrame extends javax.swing.JInternalFrame {
    private boolean autoScroll;
    
    public SerialMonitorInFrame() {
        autoScroll = true;        
        initComponents();
        
        clearSerialBt.addActionListener((e)->{serialTa.setText(null);});
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        serialSp = new javax.swing.JScrollPane();
        serialTa = new javax.swing.JTextArea();
        portsCb = new javax.swing.JComboBox<>();
        baudCb = new javax.swing.JComboBox<>();
        baudLb = new javax.swing.JLabel();
        portLb = new javax.swing.JLabel();
        clearSerialBt = new javax.swing.JButton();
        serialReadTb = new javax.swing.JToggleButton();
        autoScrollTb = new javax.swing.JToggleButton();
        serialSp1 = new javax.swing.JScrollPane();
        serialInputTa = new javax.swing.JTextArea();
        inputLb = new javax.swing.JLabel();
        inputTf = new javax.swing.JTextField();
        endCharCb = new javax.swing.JComboBox<>();
        inputBaudCb = new javax.swing.JComboBox<>();
        inputPortsCb = new javax.swing.JComboBox<>();
        clearSerialInputBt = new javax.swing.JButton();
        delaySp = new javax.swing.JSpinner();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Monitor serial");

        serialTa.setEditable(false);
        serialTa.setColumns(20);
        serialTa.setRows(5);
        serialTa.setAutoscrolls(false);
        serialSp.setViewportView(serialTa);

        baudCb.setModel(new javax.swing.DefaultComboBoxModel<>(new Integer[] { 4800, 9600, 19200, 38400, 57600, 115200 }));
        baudCb.setSelectedItem(115200);

        baudLb.setText("Baud:");

        portLb.setText("Porta:");

        clearSerialBt.setText("❌");
        clearSerialBt.setToolTipText("Limpar");

        serialReadTb.setText("Iniciar leitura");

        autoScrollTb.setSelected(true);
        autoScrollTb.setText("⏬");
        autoScrollTb.setToolTipText("Rolagem automática");

        serialInputTa.setEditable(false);
        serialInputTa.setColumns(20);
        serialInputTa.setRows(5);
        serialInputTa.setAutoscrolls(false);
        serialSp1.setViewportView(serialInputTa);

        inputLb.setText("Entrada:");

        endCharCb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "LF", "Nenhum", "Hex" }));
        endCharCb.setSelectedItem("LF");
        endCharCb.setToolTipText("End char ou entrada hex");

        inputBaudCb.setModel(new javax.swing.DefaultComboBoxModel<>(new Integer[] { 4800, 9600, 19200, 38400, 57600, 115200 }));
        inputBaudCb.setSelectedItem(115200);
        inputBaudCb.setToolTipText("Baud Rate");
        inputBaudCb.setMaximumSize(new java.awt.Dimension(110, 32767));

        inputPortsCb.setToolTipText("Porta");

        clearSerialInputBt.setText("❌");
        clearSerialInputBt.setToolTipText("Limpar");

        delaySp.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        delaySp.setToolTipText("Delay em ms");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(serialSp)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(serialReadTb)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 268, Short.MAX_VALUE)
                                .addComponent(baudLb))
                            .addComponent(portLb))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(baudCb, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, Short.MAX_VALUE)
                                .addComponent(autoScrollTb)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(clearSerialBt))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(portsCb, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(2, 2, 2))))
                    .addComponent(serialSp1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(inputLb)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(inputTf, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(endCharCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(delaySp, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(inputBaudCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(inputPortsCb, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(clearSerialInputBt)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(portsCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(portLb))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(baudCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(baudLb)
                    .addComponent(clearSerialBt)
                    .addComponent(serialReadTb)
                    .addComponent(autoScrollTb))
                .addGap(18, 18, 18)
                .addComponent(serialSp, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(inputLb)
                    .addComponent(inputTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(endCharCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inputBaudCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inputPortsCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clearSerialInputBt)
                    .addComponent(delaySp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(serialSp1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void appendBytes(byte[] bytes){
        for(byte b : bytes){
            serialTa.append(String.valueOf((char) b));
        }        
    }
    
    public void toggleAutoScroll(){
        autoScroll = !autoScroll;
        
        DefaultCaret caret = (DefaultCaret) serialTa.getCaret();       
        
        if(autoScroll){
            caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
            serialTa.setCaretPosition(serialTa.getDocument().getLength());
        }
        else caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
    }        
    
    public void serialReadTbSetText(String t){
        serialReadTb.setText(t);
    }
    
    public void updatePortsCb(String[] ports){
        portsCb.removeAllItems();
        for(String port : ports){
            if(port!=null) portsCb.addItem(port);
        }
    }
    
    public String getSelectedPort(){
        return (String) portsCb.getSelectedItem();
    }
     
    public int getSelectedBaud(){
        return (Integer) baudCb.getSelectedItem();
    }
    
    public void portsCbSetEnabled(boolean enabled){
        portsCb.setEnabled(enabled);
    }                
    
    public void showErrorMsg(String msg, String title){        
        JOptionPane.showMessageDialog(
           this,
           msg,
           title,
           JOptionPane.ERROR_MESSAGE
        );
    }
    
    public void addPortsCbListener(PopupMenuListener pml){
        portsCb.addPopupMenuListener(pml);
    }
    
    public void addSerialReadTbListener(ItemListener il){
        serialReadTb.addItemListener(il);
    }
    
    public void addAutoScrollTbListener(ActionListener al){
        autoScrollTb.addActionListener(al);
    }
    
    public void addBaudCbListener(ItemListener il){
        baudCb.addItemListener(il);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton autoScrollTb;
    private javax.swing.JComboBox<Integer> baudCb;
    private javax.swing.JLabel baudLb;
    private javax.swing.JButton clearSerialBt;
    private javax.swing.JButton clearSerialInputBt;
    private javax.swing.JSpinner delaySp;
    private javax.swing.JComboBox<String> endCharCb;
    private javax.swing.JComboBox<Integer> inputBaudCb;
    private javax.swing.JLabel inputLb;
    private javax.swing.JComboBox<String> inputPortsCb;
    private javax.swing.JTextField inputTf;
    private javax.swing.JLabel portLb;
    private javax.swing.JComboBox<String> portsCb;
    private javax.swing.JTextArea serialInputTa;
    private javax.swing.JToggleButton serialReadTb;
    private javax.swing.JScrollPane serialSp;
    private javax.swing.JScrollPane serialSp1;
    private javax.swing.JTextArea serialTa;
    // End of variables declaration//GEN-END:variables
}
