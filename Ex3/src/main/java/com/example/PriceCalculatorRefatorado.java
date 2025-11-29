package com.example;


public class PriceCalculatorRefatorado {
    
    private static final double DESCONTO_CLIENTE_REGULAR = 0.1;
    private static final double DESCONTO_CLIENTE_VIP = 0.15;
    private static final double DESCONTO_FERIADO = 0.05;
    
    public double calculatePrice(double basePrice, int customerType, boolean holiday) {
        double descontoCliente = calcularDescontoCliente(customerType);
        double descontoFeriado = calcularDescontoFeriado(holiday);
        double descontoTotal = descontoCliente + descontoFeriado;
        double precoFinal = basePrice * (1 - descontoTotal);
        return precoFinal;
    }
    
    private double calcularDescontoCliente(int customerType) {
        if (customerType == 1) {
            return DESCONTO_CLIENTE_REGULAR;
        } else if (customerType == 2) {
            return DESCONTO_CLIENTE_VIP;
        }
        return 0.0;
    }
    
    private double calcularDescontoFeriado(boolean holiday) {
        if (holiday) {
            return DESCONTO_FERIADO;
        }
        return 0.0;
    }
}

