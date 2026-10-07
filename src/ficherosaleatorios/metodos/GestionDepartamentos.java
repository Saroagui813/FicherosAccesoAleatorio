package ficherosaleatorios.metodos;

import java.io.IOException;
import java.io.RandomAccessFile;

public class GestionDepartamentos {

    public static final int LONGITUD_MAXIMA = 15;
    public static final int TAMANO_REGISTRO = 64;
    public static final int BYTES_NUM_DEP_Y_EMP = 2;

    public RandomAccessFile raf;

    public GestionDepartamentos() throws IOException {
        raf = new RandomAccessFile("ficheros/AleatorioDepart.dat", "rw");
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

    private static String quinceAsteriscos() {
        StringBuilder sb = new StringBuilder();
        while (sb.length() < LONGITUD_MAXIMA) {
            sb.append('*');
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

    private String leeTextoCompleto() throws IOException {
        char[] texto = new char[LONGITUD_MAXIMA];
        for (int i = 0; i < texto.length; i++) {
            texto[i] = raf.readChar();
        }
        return new String(texto);
    }

    public void consultaDepartamento(int numero) throws IOException {
        if (!existeDepartamento(numero)) {
            System.out.println("El departamento " + numero + " no existe.");
        } else {
            raf.seek(calculaDesplazamiento(numero));
            System.out.println("Id: " + raf.readShort());
            System.out.println("Departamento: " + leeTexto());
            System.out.println("Localidad: " + leeTexto());
            System.out.println("Número empleados: " + raf.readShort());
        }
    }

    public void actualizaNumeroEmpleados(int numeroDep, int numeroEmp) throws IOException {
        if (!existeDepartamento(numeroDep)) {
            System.out.println("El departamento " + numeroDep + " no existe.");
        } else if (numeroEmp > 32767 || numeroEmp < 0) {
            System.out.println("No puede haber " + numeroEmp + "empleados.");
        } else {
            raf.seek(calculaDesplazamiento(numeroDep) + TAMANO_REGISTRO - BYTES_NUM_DEP_Y_EMP);
            raf.writeShort(numeroEmp);
        }
    }

    public void actualizaNombreLocalidad(int numeroDep, String nombreDep, String localidad) throws IOException {
        nombreDep = nombreDep.trim();
        localidad = localidad.trim();
        if (!existeDepartamento(numeroDep)) {
            System.out.println("El departamento " + numeroDep + " no existe.");
        } else if (nombreDep.length() > LONGITUD_MAXIMA || localidad.length() > LONGITUD_MAXIMA || nombreDep.isBlank() || localidad.isBlank()) {
            System.out.println("No se puede modificar el nombre del departamento, ni la localidad. (Máximo: " + LONGITUD_MAXIMA + " caracteres)");
        } else {
            raf.seek(calculaDesplazamiento(numeroDep) + BYTES_NUM_DEP_Y_EMP);
            raf.writeChars(rellenaTexto(nombreDep));
            raf.writeChars(rellenaTexto(localidad));
        }
    }

    public void insertaDepartamento(short numeroDep, String nombreDep, String localidad, short numeroEmp) throws IOException {
        nombreDep = nombreDep.trim();
        localidad = localidad.trim();
        if (numeroDep < 1) {
            System.out.println("El número de departamento no puede ser menor que 1.");
        } else if (numeroEmp < 0) {
            System.out.println("El número de empleados no puede ser negativo.");
        } else if (nombreDep.length() > LONGITUD_MAXIMA || localidad.length() > LONGITUD_MAXIMA || nombreDep.isBlank() || localidad.isBlank()) {
            System.out.println("El nombre y la localidad deben tener entre 1 y " + LONGITUD_MAXIMA + " caracteres.");
        } else if (existeDepartamento(numeroDep)) {
            System.out.println("El departamento " + numeroDep + " ya existe.");
        } else {
            if (calculaDesplazamiento(numeroDep) > raf.length()) {
                raf.seek(raf.length());
                while (raf.getFilePointer() < calculaDesplazamiento(numeroDep)) {
                    escribirPosicionesNoUtilizadas();
                }
            }
            raf.seek(calculaDesplazamiento(numeroDep));
            escribeRegistro(numeroDep, nombreDep, localidad, numeroEmp);
        }
    }

    public void eliminaDepartamento(short numeroDep) throws IOException {
        if (numeroDep < 1) {
            System.out.println("El número de departamento no puede ser menor que 1.");
        } else if (!existeDepartamento(numeroDep)) {
            System.out.println("El departamento " + numeroDep + " no existe.");
        } else {
            raf.seek(calculaDesplazamiento(numeroDep));
            raf.writeShort(-1);
            raf.writeChars(quinceAsteriscos());
            raf.writeChars(quinceAsteriscos());
            raf.writeShort(-1);
        }
    }

    public void listadoDepartamentos() throws IOException {
        raf.seek(0);
        int contador = 0;
        while (raf.getFilePointer() < raf.length()) {
            short numDep = raf.readShort();
            if (numDep > 0) {
                String nombre = leeTexto();
                String localidad = leeTexto();
                short empleados = raf.readShort();

                System.out.println("Departamento: " + numDep);
                System.out.println("Nombre: " + nombre);
                System.out.println("Localidad: " + localidad);
                System.out.println("Empleados: " + empleados);
                contador++;
            } else {
                raf.skipBytes(TAMANO_REGISTRO - 2);
            }
        }
        if (contador == 0) {
            System.out.println("No hay departamentos.");
        } else {
            System.out.println("Contador de departamentos: " + contador);
        }
    }

    public void inspeccionFisica() throws IOException {
        int posicion = 1;
        while (calculaDesplazamiento(posicion) < raf.length()) {
            raf.seek(calculaDesplazamiento(posicion));
            int id = raf.readShort();
            String estado;
            if (id == posicion) {
                estado = "Activa";
            } else if (id == 0) {
                estado = "Nunca utilizada";
            } else if (id == -1) {
                estado = "Eliminada";
            } else {
                estado = "Anómala";
            }
            System.out.println("Posición: " + posicion);
            System.out.println("Desplazamiento: " + calculaDesplazamiento(posicion));
            System.out.println("Id según posición: " + posicion);
            System.out.println("Id almacenamiento: " + id);
            System.out.println("Estado: " + estado);
            if (calculaDesplazamiento(posicion) < (raf.length() - TAMANO_REGISTRO)) {
                System.out.println("-");
            }
            posicion++;
        }
    }

    public void estadisticas() throws IOException {
        raf.seek(0);
        int posicion = 1;
        int contadorActivos = 0;
        int contadorEliminados = 0;
        int contadorNoUtilizadas = 0;
        int sumaEmpleados = 0;
        while (calculaDesplazamiento(posicion) < raf.length()) {
            raf.seek(calculaDesplazamiento(posicion));
            int id = raf.readShort();
            if (posicion == id) {
                contadorActivos++;
                raf.skipBytes(TAMANO_REGISTRO - BYTES_NUM_DEP_Y_EMP - BYTES_NUM_DEP_Y_EMP);
                sumaEmpleados += raf.readShort();
            } else if (id == -1) {
                contadorEliminados++;
            } else if (id == 0) {
                contadorNoUtilizadas++;
            }
            posicion++;
        }
        double porcentaje;
        if (contadorNoUtilizadas + contadorEliminados != 0 ) {
            porcentaje = (double) contadorActivos / (contadorNoUtilizadas + contadorEliminados) * 100;
        } else {
            porcentaje = 0;
        }
        System.out.println("Longitud fichero en bytes: " + raf.length());
        System.out.println("Hay " + contadorActivos + " departamentos activos.");
        System.out.println("Hay " + contadorEliminados + " departamentos eliminados.");
        System.out.println("Hay " + contadorNoUtilizadas + " departamentos sin utilizar.");
        System.out.println("Hay " + sumaEmpleados + " empleados en total.");
        System.out.println("El " + porcentaje + "% de los departamentos sin utilizar están ocupados.");
    }

    public void integridad() throws IOException {
        long longitud = raf.length();
        long numRegistros = longitud / TAMANO_REGISTRO;
        boolean hayAnomalia = longitud % TAMANO_REGISTRO != 0;
        if (hayAnomalia) {
            System.out.println("La longitud fichero no es múltiplo de 64.");
        }
        for (int i = 0; i < numRegistros; i++) {
            int posicion = i + 1;
            long desplazamiento = calculaDesplazamiento(posicion);
            raf.seek(desplazamiento);
            short id = raf.readShort();
            String nombre = leeTextoCompleto();
            String localidad = leeTextoCompleto();
            short empleados = raf.readShort();

            boolean activa = (id == posicion) && !nombre.trim().isEmpty() && !localidad.trim().isEmpty() && (empleados >= 0);
            boolean nuncaUtilizada = (id == 0) && nombre.equals(quinceGuiones()) && localidad.equals(quinceGuiones()) && (empleados == 0);
            boolean eliminado = (id == -1)  && nombre.equals(quinceAsteriscos()) && localidad.equals(quinceAsteriscos()) && (empleados == -1);

            if (!activa && !nuncaUtilizada && !eliminado) {
                System.out.println("Hay un registro con anomalía en el byte " + desplazamiento);
                hayAnomalia = true;
            }
        }
        if (!hayAnomalia) {
            System.out.println("No hay anomalías en el fichero.");
        }
    }
}
