package edu.proyecto.modulos.jose;

import java.util.*;

public class ModulosJose {
    public static void lanzaDado() {
        System.out.println("Lanzamos el dado");
        Random r = new Random();
        int dado = r.nextInt(6) + 1;
        System.out.println("El numero en el dado es " + dado);
    }
    public static void dibujarDado(int dado){
        switch (dado){
            case'4':
                System.out.println("""
                         -------
                        |    * *    |
                        |    * *    |
                        |           |
                          -------
                        """);
                break;
            case'5':
                System.out.println("""
                         -------
                        |    * *    |
                        |    * *    |
                        |     *     |
                          -------
                        """);
                break;
            case'6':
                System.out.println("""
                         -------
                        |    * *    |
                        |    * *    |
                        |    * *    |
                          -------
                        """);
                break;
        }

    }
}