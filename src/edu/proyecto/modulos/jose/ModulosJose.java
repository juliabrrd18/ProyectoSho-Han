package edu.proyecto.modulos.jose;

import java.util.*;

public class ModulosJose {
    public static void lanzaDado() {
        System.out.println("Lanzamos el dado");
        Random r = new Random();
        int dado = r.nextInt(6) + 1;
        System.out.println("El numero en el dado es " + dado);
    }
}