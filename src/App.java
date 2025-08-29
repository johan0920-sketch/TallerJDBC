import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class App {
    static String url = "jdbc:mysql://localhost:3306/desa_ii";
    static String userName = "root";
    static String password = "Mysql";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(url, userName, password);
             Scanner sc = new Scanner(System.in)) {

            EstudiantesServices estudiantesServices = new EstudiantesServices();

            int opcion;
            do {
                System.out.println("\n=== MENÚ ESTUDIANTES ===");
                System.out.println("1. Insertar Estudiante");
                System.out.println("2. Actualizar Estudiante (nombre, apellido, edad, estado civil)");
                System.out.println("3. Eliminar Estudiante");
                System.out.println("4. Consultar todos los estudiantes");
                System.out.println("5. Consultar Estudiante por correo");
                System.out.println("6. Salir del programa");
                System.out.print("Seleccione una opción: ");

                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1:
                        estudiantesServices.insertarEstudiante(conn, sc);
                        break;
                    case 2:
                        estudiantesServices.actualizarEstudiante(conn, sc);
                        break;
                    case 3:
                        estudiantesServices.eliminarEstudiante(conn, sc);
                        break;
                    case 4:
                        estudiantesServices.consultarTodos(conn);
                        break;
                    case 5:
                        estudiantesServices.consultarPorcorreo(conn, sc);
                        break;
                    case 6:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida, intente de nuevo.");
                }

            } while (opcion != 6);

        } catch (Exception e) {
            System.out.println("Error en la conexión o ejecución: " + e.getMessage());
        }
    }
}

