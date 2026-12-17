package edu.proyecto.modulos.julia;

public class ModulosJulia {


    public static void dibujarDados(int dado){

       switch(dado){

           case '1' -> System.out.println("""
                            -------
                           |       |
                           |   *   |
                           |       |
                            -------
                           """);

           case '2' -> System.out.println("""
                            -------
                           |   *   |
                           |       |
                           |   *   |
                            -------
                           """);
           case '3' -> System.out.println("""
                            -------
                           |   *   |
                           |   *   |
                           |   *   |
                            -------
                           """);

       }

    }


}
