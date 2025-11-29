package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClassificadorValorTest {
    
    private ClassificadorValor classificador;
    
    @BeforeEach
    void setUp() {
        classificador = new ClassificadorValor();
    }
    
    @Test
    void deveClassificarValorAlto() {
        assertEquals("ALTO", classificador.classificar(15));
    }
    
    @Test
    void deveClassificarValorMedio() {
        assertEquals("MÉDIO", classificador.classificar(10));
    }
    
    @Test
    void deveClassificarValorBaixo() {
        assertEquals("BAIXO", classificador.classificar(5));
    }
}


