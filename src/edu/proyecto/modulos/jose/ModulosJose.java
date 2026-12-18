package edu.proyecto.modulos.jose;

import java.util.*;

public class ModulosJose {


    public static int lanzaDado() {
        System.out.println("Lanzamos el dado");
        Random r = new Random();
        int dado = r.nextInt(6) + 1;

        return dado;
    }

    public static void dibujarCuatro() {
        System.out.println(" -------");
        System.out.println("| *   * |");
        System.out.println("|       |");
        System.out.println("| *   * |");
        System.out.println(" -------");
    }

    public static void dibujarCinco() {
        System.out.println(" -------");
        System.out.println("| *   * |");
        System.out.println("|   *   |");
        System.out.println("| *   * |");
        System.out.println(" -------");
    }

    public static void dibujarSeis() {
        System.out.println(" -------");
        System.out.println("| *   * |");
        System.out.println("| *   * |");
        System.out.println("| *   * |");
        System.out.println(" -------");
    }


    public static String parImpar(int numero) {
        if (numero % 2 == 0) {
            return "CHO";
        } else {
            return "HAN";
        }
    }

    public static String elegirChoHan() {
        while (true) {
            System.out.println("Elige: [1] CHO  [2] HAN");
            int entrada = new Scanner(System.in).nextInt();

            String resultado = " ";

            if (entrada == 1) {
                resultado = "CHO";
            } else if (entrada == 2) {
                resultado = "HAN";
            } else {
                resultado = "Error: opción no válida, escribe 1 o 2.";
            }

            return resultado;
        }

    }


}