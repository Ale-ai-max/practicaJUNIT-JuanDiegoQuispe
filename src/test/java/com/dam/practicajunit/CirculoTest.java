package com.dam.practicajunit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Clase de tests unitarios para la clase Circulo.
 * @author JuanDiego Quispe
 */
public class CirculoTest {

    
    @Test
    public void testConstructorVacio() {
        Circulo c = new Circulo();
        double esperado = 0;
        double real = c.getRadio();
        assertEquals(esperado, real);
    }


    
    @Test
    public void testGetRadio() {
        Circulo c = new Circulo(5.0);
        double esperado = 5.0;
        double real = c.getRadio();
        assertEquals(esperado, real);
    }


     
    @Test
    public void testSetRadio() {
        Circulo c = new Circulo(3.0);
        c.setRadio(7.5);
        double esperado = 7.5;
        double real = c.getRadio();
        assertEquals(esperado, real);
    }


    @Test
    public void testCalcularArea() {
        Circulo c = new Circulo(1.0);
        double esperado = Math.PI;
        double real = c.calcularArea();
        assertEquals(esperado, real, 0.0);
    }

   
    @Test
    public void testCalcularPerimetro() {
        Circulo c = new Circulo(2.0);
        double esperado = 4 * Math.PI;
        double real = c.calcularPerimetro();
        assertEquals(esperado, real, 0.01);
    }

  
    @Test
    public void testMostrarRadio() {
        Circulo c = new Circulo(4.0);
        double esperado = 4.0;
        double real = Circulo.mostrarRadio(c);
        assertEquals(esperado, real);
    }



    @Test
    public void testMayorCirculo() {
        Circulo c1 = new Circulo(5.0);
        Circulo c2 = new Circulo(8.0);
        Circulo esperado = c2;
        Circulo real = Circulo.mayorCirculo(c1, c2);
        assertEquals(esperado, real);
    }


}


