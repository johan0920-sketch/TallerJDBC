import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class App {
    static String url = "jdbc:mysql://localhost:3307/testdb";
    static String userName = "root";
    static String password = "";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(url, userName, password)) {
            EstudianteServices estudianteServices = new EstudianteServices();
            Scanner scanner = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n===== MENÚ ESTUDIANTES =====");
                System.out.println("1. Obtener número de estudiantes");
                System.out.println("2. Insertar estudiante (datos fijos)");
                System.out.println("3. Actualizar estudiante (datos fijos)");
                System.out.println("4. Eliminar estudiante (datos fijos)");
                System.out.println("5. Insertar estudiante (con valores)");
                System.out.println("6. Actualizar estudiante (con valores)");
                System.out.println("7. Eliminar estudiante (con valores)");
                System.out.println("8. Listar estudiantes");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); 
                switch (opcion) {
                    case 1:
                        estudianteServices.obtenerNumeroEstudiantes(conn);
                        break;
                    case 2:
                        estudianteServices.insertarEstudiante(conn);
                        break;
                    case 3:
                        estudianteServices.actualizarEstudiante(conn);
                        break;
                    case 4:
                        estudianteServices.eliminarEstudiante(conn);
                        break;
                    case 5:
                        estudianteServices.insertarEstudianteConValores(conn);
                        break;
                    case 6:
                        estudianteServices.actualizarEstudianteConValores(conn);
                        break;
                    case 7:
                        estudianteServices.eliminarEstudianteConValores(conn);
                        break;
                    case 8:
                        estudianteServices.obtenerEstudiantesConValores(conn);
                        break;
                    case 0:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción inválida, intente de nuevo.");
                }
            } while (opcion != 0);

            scanner.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
