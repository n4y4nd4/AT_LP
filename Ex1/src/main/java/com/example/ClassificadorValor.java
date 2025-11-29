package com.example;

public class ClassificadorValor {
    
    private static final int VALOR_ALTO = 10;
    private static final int CASO_RARO = -9999;
    private static final int VALOR_MEDIO = 10;
    
    public String classificar(int valor) {
        if (ehCasoRaro(valor)) {
            return "CASO_RARO";
        }
        
        if (ehAlto(valor)) {
            return "ALTO";
        }
        
        if (ehMedio(valor)) {
            return "MÉDIO";
        }
        
        return "BAIXO";
    }
    
    public void imprimirClassificacao(int valor) {
        System.out.println(classificar(valor));
    }
    
    private boolean ehCasoRaro(int valor) {
        return valor == CASO_RARO;
    }
    
    private boolean ehAlto(int valor) {
        return valor > VALOR_ALTO;
    }
    
    private boolean ehMedio(int valor) {
        return valor == VALOR_MEDIO;
    }
}

