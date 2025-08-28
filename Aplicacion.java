/* Se crea la base de datos con las siguientes sentencias:

CREATE TABLE estudiantes (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    email VARCHAR(50) NOT NULL UNIQUE,
    edad INT NOT NULL,
    estadocivil ENUM('Soltero', 'Casado', 'Viudo', 'Union_libre', 'Divorciado') NOT NULL
);
    
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Aplicacion {

    static String url = "jdbc:mariadb://localhost:3306/tallerjdbc";
    static String user = "root";
    static String password = "";
    public static void main(String[] args) {
                try(Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("Conectado a la base de datos!");
                } else {
                System.out.println("Error a la hora de hacer la conexión!");
                     }
           
            Servicios services = new Servicios();
            Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Ingresar nuevo estudiante");
            System.out.println("2. Actualizar estudiante");
            System.out.println("3. Eliminar estudiante por ID");
            System.out.println("4. Consultar todos los estudiantes");
            System.out.println("5. Consultar estudiante por email");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    services.digitarEstudiante(conn);
                    break;
                case "2":
                    services.actualizarEstudiante(conn);
                    break;
                case "3":
                    services.eliminarEstudiante(conn);
                    break;
                case "4":
                    services.consultarEstudiantes(conn);
                    break;
                case "5":
                    services.consultarEstudianteEmail(conn);
                    break;
                case "6":
                    System.out.println("Finalizando programa.");
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
           
           
           
           
           
           
                    }
            catch (SQLException e) {
                System.err.println("SQL Exception: " + e.getMessage());
            }
    }
}