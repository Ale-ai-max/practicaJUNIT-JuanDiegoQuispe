package com.dam.practicajunit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Clase de tests unitarios para la clase Circulo.
 * @author JuanDiego Quispe
 */
public class CirculoTest {

    /**
     * Test del constructor vacio.
     * Crea un objeto usando el constructor sin parametros
     * y comprueba que el radio se inicializa a 0.
     */
    @Test
    public void testConstructorVacio() {
        Circulo c = new Circulo();
        double esperado = 0;
        double real = c.getRadio();
        assertEquals(esperado, real);
    }
}