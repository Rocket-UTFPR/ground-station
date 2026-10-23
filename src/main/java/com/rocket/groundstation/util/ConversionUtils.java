package com.rocket.groundstation.util;


public class ConversionUtils {
    
    public static byte[] hexToBytes(String hex) {
        hex = hex.replaceAll("\\s+", "");
        
        if(hex.length()%2 != 0) throw new IllegalArgumentException("A quantidade de dígitos deve ser par");
        
        byte[] bytes = new byte[hex.length()/2];
        
        for(int i = 0; i<bytes.length; i++){
            bytes[i] = (byte) Integer.parseInt(hex.substring(i*2, i*2+2), 16);
        }
        
        return bytes;
    }
    
    public static byte[] decimalToBytes(String numbers) {
        String[] valores = numbers.trim().split("\\s+");
        byte[] bytes = new byte[valores.length];
        
        for(int i = 0; i<valores.length; i++){
            int valor = Integer.parseInt(valores[i]);
                
            if(valor<0 || valor>255) throw new IllegalArgumentException("Valor fora do intervalo 0-255: " + valor);
            
            bytes[i] = (byte) valor;
        }
        
        return bytes;
    }
}
