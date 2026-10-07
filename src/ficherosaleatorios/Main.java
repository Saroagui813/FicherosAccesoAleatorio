package ficherosaleatorios;

import ficherosaleatorios.metodos.GestionDepartamentos;
import org.iesalandalus.programacion.utilidades.Entrada;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            GestionDepartamentos ficheroGestion = new GestionDepartamentos();
            int opcion;

            do {
                System.out.println("===== MENÚ =====");
                System.out.println("1. Longitud");
                System.out.println("2. Consultar departamento");
                System.out.println("3. Insertar departamento");
                System.out.println("4. Modificar empleados");
                System.out.println("5. Modificar nombre y localidad");
                System.out.println("6. Eliminar departamento");
                System.out.println("7. Listar departamentos");
                System.out.println("8. Inspección física");
                System.out.println("9. Estadísticas");
                System.out.println("10. Integridad");
                System.out.println("0. Salir");
                System.out.print("Opción: ");

                opcion = Entrada.entero();

                switch (opcion) {
                    case 1:
                        System.out.println("===== Longitud =====");
                        System.out.println(ficheroGestion.raf.length() + " bytes");
                        break;

                    case 2:
                        System.out.println("===== consultaDepartamento() =====");
                        System.out.print("Número de departamento: ");
                        ficheroGestion.consultaDepartamento(Entrada.entero());
                        break;

                    case 3:
                        System.out.println("===== insertaDepartamento() =====");
                        System.out.print("Número: ");
                        short numero = (short) Entrada.entero();
                        System.out.print("Nombre: ");
                        String nombre = Entrada.cadena();
                        System.out.print("Localidad: ");
                        String localidad = Entrada.cadena();
                        System.out.print("Empleados: ");
                        short empleados = (short) Entrada.entero();
                        ficheroGestion.insertaDepartamento(numero, nombre, localidad, empleados);
                        break;

                    case 4:
                        System.out.println("===== actualizaNumeroEmpleados() =====");
                        System.out.print("Número de departamento: ");
                        int depEmpleados = Entrada.entero();
                        System.out.print("Nuevo número de empleados: ");
                        ficheroGestion.actualizaNumeroEmpleados(depEmpleados, Entrada.entero());
                        break;

                    case 5:
                        System.out.println("===== actualizaNombreLocalidad() =====");
                        System.out.print("Número de departamento: ");
                        int dep = Entrada.entero();
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = Entrada.cadena();
                        System.out.print("Nueva localidad: ");
                        ficheroGestion.actualizaNombreLocalidad(dep, nuevoNombre, Entrada.cadena());
                        break;

                    case 6:
                        System.out.println("===== eliminaDepartamento() =====");
                        System.out.print("Número de departamento: ");
                        short depEliminar = (short) Entrada.entero();
                        System.out.print("Confirma con S para eliminar: ");
                        if (Entrada.cadena().equalsIgnoreCase("S")) {
                            ficheroGestion.eliminaDepartamento(depEliminar);
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }
                        break;

                    case 7:
                        System.out.println("===== listadoDepartamentos() =====");
                        ficheroGestion.listadoDepartamentos();
                        break;

                    case 8:
                        System.out.println("===== inspeccionFisica() =====");
                        ficheroGestion.inspeccionFisica();
                        break;

                    case 9:
                        System.out.println("===== estadisticas() =====");
                        ficheroGestion.estadisticas();
                        break;

                    case 10:
                        System.out.println("===== integridad() =====");
                        ficheroGestion.integridad();
                        break;

                    case 0:
                        System.out.println("Fin del programa.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            } while (opcion != 0);

            ficheroGestion.raf.close();
        } catch (IOException e) {
            System.out.println("Error de acceso al fichero: " + e.getMessage());
        }
    }
}