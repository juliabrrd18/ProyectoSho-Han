package edu.proyecto.modulos.julia;


import static edu.proyecto.modulos.jose.ModulosJose.*;

public class ModulosJulia {

    public static void dibujarUno() {
        System.out.println(" -------");
        System.out.println("|       |");
        System.out.println("|   *   |");
        System.out.println("|       |");
        System.out.println(" -------");
    }

    public static void dibujarDos() {
        System.out.println(" -------");
        System.out.println("| *     |");
        System.out.println("|       |");
        System.out.println("|     * |");
        System.out.println(" -------");
    }

    public static void dibujarTres() {
        System.out.println(" -------");
        System.out.println("| *     |");
        System.out.println("|   *   |");
        System.out.println("|     * |");
        System.out.println(" -------");
    }

    public static void dibujarDado(int numero) {
        switch (numero) {
            case 1 -> dibujarUno();
            case 2 -> dibujarDos();
            case 3 -> dibujarTres();
            case 4 -> dibujarCuatro();
            case 5 -> dibujarCinco();
            case 6 -> dibujarSeis();
            default -> System.out.println("Número de dado no válido");
        }


    }

    public static String lanzarDosDados() {
        int dado1 = lanzaDado();
        int dado2 = lanzaDado();

        System.out.println("Primer dado: " + dado1);
        dibujarDado(dado1);
        System.out.println("Segundo dado: " + dado2);
        dibujarDado(dado2);

        int suma = dado1 + dado2;
        System.out.println("Suma: " + suma);

        return parImpar(suma);
    }



}
