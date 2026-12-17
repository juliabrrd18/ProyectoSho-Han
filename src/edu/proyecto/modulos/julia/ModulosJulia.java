package edu.proyecto.modulos.julia;

import static edu.proyecto.modulos.jose.ModulosJose.dibujarDado;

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

    public static void recibirDado (int dado){

        if (dado == 1){
            dibujarDados(1);
        }else if (dado == 2){
            dibujarDados(2);
        }else if (dado == 3){
            dibujarDados(3);
        }else if (dado == 4){
           dibujarDado(4);
        }else if (dado == 5){
            dibujarDado(5);
        }else if (dado == 6){
            dibujarDado(6);
        }

    }


}
