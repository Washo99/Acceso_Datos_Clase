
import org.example.Empleado;
import org.example.EmpleadoDAO;

import java.sql.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmpleadoDAO dao = new EmpleadoDAO();

        int opcion;

        do {

            System.out.println("GESTIÓN DE EMPLEADOS");
            System.out.println("1. Insertar empleado");
            System.out.println("2. Listar empleados");
            System.out.println("3. Buscar empleado por ID");
            System.out.println("4. Actualizar empleado");
            System.out.println("5. Eliminar empleado");
            System.out.println("0. Salir");
            System.out.print("Opción: ");


            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    Empleado nuevo = new Empleado();

                    System.out.print("Nombre: ");
                    nuevo.setNombre(sc.nextLine());

                    System.out.print("Puesto: ");
                    nuevo.setPuesto(sc.nextLine());

                    System.out.print("Tipo jornada: ");
                    nuevo.setTipoJornada(sc.nextLine());

                    System.out.print("Email: ");
                    nuevo.setEmail(sc.nextLine());

                    System.out.print("Teléfono: ");
                    nuevo.setTelefono(sc.nextLine());

                    System.out.print("Fecha contratación (YYYY-MM-DD): ");
                    nuevo.setFechaContratacion(Date.valueOf(sc.nextLine()));

                    System.out.print("Salario por hora: ");
                    nuevo.setSalarioHora(sc.nextDouble());

                    System.out.print("Activo (true/false): ");
                    nuevo.setActivo(sc.nextBoolean());


                    dao.insertar(nuevo);
                    System.out.println("Empleado insertado exitosamente");
                    break;

                case 2:
                    System.out.println("Lista de empleados");
                    for (Empleado e : dao.listarTodos()) {
                        System.out.println(
                                e.getIdEmpleado() + " - " +
                                        e.getNombre() + " - " +
                                        e.getPuesto()
                        );
                    }
                    break;

                case 3:
                    System.out.print("ID del empleado: ");
                    int idBuscar = sc.nextInt();

                    Empleado encontrado = dao.buscarPorId(idBuscar);
                    if (encontrado != null) {
                        System.out.println("Empleado encontrado:\n" +
                                encontrado.getNombre() + " - " + encontrado.getPuesto());
                    } else {
                        System.out.println("No existe este empleado.");
                    }
                    break;

                case 4:
                    Empleado actualizar = new Empleado();
                    System.out.print("ID del empleado a actualizar: ");
                    actualizar.setIdEmpleado(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    actualizar.setNombre(sc.nextLine());

                    System.out.print("Nuevo puesto: ");
                    actualizar.setPuesto(sc.nextLine());

                    System.out.print("Nuevo tipo jornada: ");
                    actualizar.setTipoJornada(sc.nextLine());

                    System.out.print("Nuevo email: ");
                    actualizar.setEmail(sc.nextLine());

                    System.out.print("Nuevo teléfono: ");
                    actualizar.setTelefono(sc.nextLine());

                    System.out.print("Nueva fecha contratación (YYYY-MM-DD): ");
                    actualizar.setFechaContratacion(Date.valueOf(sc.nextLine()));

                    System.out.print("Nuevo salario hora: ");
                    actualizar.setSalarioHora(sc.nextDouble());

                    System.out.print("Activo (true/false): ");
                    actualizar.setActivo(sc.nextBoolean());

                    dao.actualizar(actualizar);
                    System.out.println("Empleado actualizado");
                    break;

                case 5:
                    System.out.print("ID del empleado a eliminar: ");
                    dao.eliminar(sc.nextInt());
                    System.out.println("Empleado eliminado exitosamente");
                    break;
            }

        } while (opcion != 0);

        System.out.println("¡Programa finalizado!");
    }
}

