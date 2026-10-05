package ficherosaleatorios.metodos;

import java.io.IOException;
import java.io.RandomAccessFile;

public class GestionDepartamentos {

    public static final int LONGITUD_MAXIMA = 15;
    public static final int TAMANO_REGISTRO = 64;

    public RandomAccessFile raf;

    public GestionDepartamentos() throws IOException {
        raf = new RandomAccessFile("AleatorioDepart.dat", "rw");
    }

    private static String rellenaTexto(String texto) {
        int espacios = LONGITUD_MAXIMA - texto.length();
        StringBuilder sb = new StringBuilder(texto);
        for (int i = 0; i < espacios; i++) {
            sb.append(' ');
        }
        return sb.toString();
    }

    private static String quinceGuiones() {
        StringBuilder sb = new StringBuilder();
        while (sb.length() < LONGITUD_MAXIMA) {
            sb.append('-');
        }
        return sb.toString();
    }

    public void escribirPosicionesNoUtilizadas() throws IOException {
        raf.writeShort(0);
        raf.writeChars(quinceGuiones());
        raf.writeChars(quinceGuiones());
        raf.writeShort(0);
    }

    private long calculaDesplazamiento(int numero) {
        return (long) (numero - 1) * TAMANO_REGISTRO;
    }

    public boolean existeDepartamento(int numero) throws IOException {
        long desplazamiento = calculaDesplazamiento(numero);

        if (desplazamiento >= raf.length()) {
            return false;
        }

        raf.seek(desplazamiento);
        short numeroAlmacenado = raf.readShort();

        return numeroAlmacenado == numero;
    }

    public void escribeRegistro(int numero, String nombre, String localidad, int empleados) throws IOException {
        raf.writeShort(numero);
        raf.writeChars(rellenaTexto(nombre));
        raf.writeChars(rellenaTexto(localidad));
        raf.writeShort(empleados);
    }

    public String leeTexto() throws IOException {
        char[] texto = new char[LONGITUD_MAXIMA];
        for (int i = 0; i < texto.length; i++) {
            texto[i] = raf.readChar();
        }
        return new String(texto).trim();
    }

    public void consultaDepartamento(int numero) throws IOException {
        if (!existeDepartamento(numero)) {
            System.out.println("El departamento " + numero + " no existe.");
        } else {
            raf.seek(calculaDesplazamiento(numero));
            System.out.println(raf.readShort());
            System.out.println(leeTexto());
            System.out.println(leeTexto());
            System.out.println(raf.readShort());

        }
    }


}
