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
            case'4'->{
                System.out.println("""
                         -------
                        |    * *    |
                        |    * *    |
                        |           |
                          -------
                        """);
            }
            case'5'->{
                System.out.println("""
                         -------
                        |    * *    |
                        |    * *    |
                        |     *     |
                          -------
                        """);
            }
            case'6'->{
                System.out.println("""
                         -------
                        |    * *    |
                        |    * *    |
                        |    * *    |
                          -------
                        """);
            }
        }
    }
    public static void parImparDado(int dado){
        int pares = dado%2;
        if (pares == 0){
            System.out.println("CHO");
        }else {
            System.out.println("HAN");


        }
    }
    public static void eleccionDado(){
        boolean repetir = true;
        while (repetir){
            System.out.println("Quieres ser CHO(1) o HAN(2)");
            int eleccion = new  Scanner(System.in).nextInt();
            if (eleccion == 1){
                System.out.println("CHO");
                repetir = false;
            }else if (eleccion == 2){
                System.out.println("HAN");
                repetir = false;
            }else {
                System.out.println("ERROR FATAL ACTIVANDO AUTODESTRUCTIVO");
            }
        }
    }
}