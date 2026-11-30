package poo.examenpractico.vista;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class VistaConsolaTest {

    @Test
    public void testTablero() {
        // Redirige la salida de consola para capturar lo que se imprime
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        VistaConsola vista = new VistaConsola();
        char[][] tablero = new char[10][10];

        // Llena el tablero oculto y pone dos valores de prueba
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
              tablero[f][c] = '#';
            }
        }
        tablero[0][0] = '1';
        tablero[1][1] = 'X';

        vista.mostrarTablero(tablero);
        String res = out.toString();

        Assertions.assertTrue(res.contains("A  1 "));
        Assertions.assertTrue(res.contains("B  #  X "));
        Assertions.assertTrue(res.contains("J "));
    }

    @Test
    public void testCoordenada() {
      // Simula entrada por teclado con espacios
      System.setIn(new ByteArrayInputStream("  a5  \n".getBytes()));

      VistaConsola vista = new VistaConsola();
      Assertions.assertEquals("a5", vista.pedirCoordenada());
    }

    @Test
    public void testEntrada() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        System.setIn(new ByteArrayInputStream("  Johnny  \n".getBytes()));

        VistaConsola vista = new VistaConsola();
        String dato = vista.pedirEntrada("Ingrese nombre: ");

        Assertions.assertEquals("Johnny", dato);
        Assertions.assertTrue(out.toString().contains("Ingrese nombre: "));
    }

    @Test
    public void testMensajes() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        VistaConsola vista = new VistaConsola();
        vista.mostrarError("Coordenada invalida");
        vista.mostrarMinaEnCasilla("B2");
        vista.mostrarCasillaVacia("C3");

        String res = out.toString();
        Assertions.assertTrue(res.contains("Error: Coordenada invalida"));
        Assertions.assertTrue(res.contains("Boom!! Había una mina (X) en la casilla B2."));
        Assertions.assertTrue(res.contains("Casilla C3 vacía (V)"));
    }

    @Test
    public void testGana() {
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      System.setOut(new PrintStream(out));

      VistaConsola vista = new VistaConsola();
      vista.mostrarResultadoPartida(true);

      Assertions.assertTrue(out.toString().contains("VICTORIA!"));
    }

    @Test
    public void testPierde() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        VistaConsola vista = new VistaConsola();
        vista.mostrarResultadoPartida(false);

        Assertions.assertTrue(out.toString().contains("DERROTA!"));
    }
}