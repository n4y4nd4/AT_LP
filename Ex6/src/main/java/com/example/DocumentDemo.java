package com.example;

public class DocumentDemo {
    
    public static void main(String[] args) {
        Document pdf = new PdfDocument();
        Document html = new HtmlDocument();
        Document word = new WordDocument();
        
        System.out.println("=== Demonstração de Polimorfismo ===");
        pdf.print();
        html.print();
        word.print();
    }
}

