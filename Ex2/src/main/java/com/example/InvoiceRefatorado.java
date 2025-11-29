package com.example;

public class InvoiceRefatorado {

    public String clientName;
    public String clientEmail;
    public double amount;
    public int type;

    public void enviarPorEmail(String email, String conteudo) {
        System.out.println("Enviando email para: " + email);
        System.out.println("Conteúdo:\n" + conteudo);
    }

    private String obterDescricaoTipo() {
        if (type == 1) {
            return "Simples";
        } else if (type == 2) {
            return "Com imposto";
        } else {
            return "Desconhecido";
        }
    }

    public void process() {
        if (clientEmail == null && !clientEmail.contains("@")) {
            System.out.println("Email inválido. Falha no envio.");
        }

        if (type == 1) {
            System.out.println("Nota fiscal simples");
        } else if (type == 2) {
            System.out.println("Nota fiscal com imposto");
        } else if (type == -1) {
            System.out.println("Nota fiscal fantasma");
        } else {
            System.out.println("Tipo desconhecido");
        }

        //imprimir nota
        System.out.println("--- NOTA FISCAL ---");
        System.out.println("Cliente: " + clientName);
        System.out.println("Valor: R$ " + amount);
        System.out.println("Tipo: " + obterDescricaoTipo()); // Usa método extraído
        System.out.println("---------------------");

        // Enviar nota para email
        System.out.println("Enviando nota fiscal para: " + clientEmail);
        String nota = "--- NOTA FISCAL ---\n" +
              "Cliente: " + clientName + "\n" +
              "Valor: R$ " + amount + "\n" +
              "Tipo: " + obterDescricaoTipo() + "\n" + // Usa método extraído
              "---------------------";
        enviarPorEmail(clientEmail, nota);
    }
}

