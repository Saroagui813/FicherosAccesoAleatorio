package ficherosaleatorios;

import ficherosaleatorios.metodos.GestionDepartamentos;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            GestionDepartamentos prueba = new GestionDepartamentos();

            // Solo se crea el fichero de prueba si está vacío
            if (prueba.raf.length() == 0) {
                for (int i = 0; i < 4; i++) {
                    prueba.escribirPosicionesNoUtilizadas();             // posiciones 1 a 4
                }
                prueba.escribeRegistro(5, "Ventas", "Madrid", 12);   // posición 5
            }

            System.out.println("Longitud: " + prueba.raf.length());
            prueba.consultaDepartamento(5);
            prueba.consultaDepartamento(3);

            prueba.raf.close();
        } catch (IOException e) {
            System.out.println("Error de acceso al fichero: " + e.getMessage());
        }
    }
}
