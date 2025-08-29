import java.sql.*;
import java.util.Scanner;

public class EstudiantesServices {

    // 1. Insertar estudiante
    public void insertarEstudiante(Connection conn, Scanner sc) {
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese estado_civil: ");
        String estadoCivil = sc.nextLine();
        System.out.print("Ingrese correo: ");
        String correo = sc.nextLine();

        String sql = "INSERT INTO estudiantes (nombre, edad, estado_civil, correo) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, edad);
            ps.setString(3, estadoCivil);
            ps.setString(4, correo);
            ps.executeUpdate();
            System.out.println(" Estudiante insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar estudiante: " + e.getMessage());
        }
    }

    // 2. Actualizar estudiante (solo nombre, apellido, edad, estado civil)
    public void actualizarEstudiante(Connection conn, Scanner sc) {
        System.out.print("Ingrese correo del estudiante a actualizar: ");
        String correo = sc.nextLine();
        System.out.print("Ingrese nuevo nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese nueva edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese nuevo estado_civil: ");
        String estadoCivil = sc.nextLine();

        String sql = "UPDATE estudiantes SET nombre=?, apellido=?, edad=?, estado_civil=? WHERE correo=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(3, edad);
            ps.setString(4, estadoCivil);
            ps.setString(5, correo);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println(" Estudiante actualizado correctamente.");
            } else {
                System.out.println("No se encontró estudiante con ese correo.");
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar estudiante: " + e.getMessage());
        }
    }

    // 3. Eliminar estudiante
    public void eliminarEstudiante(Connection conn, Scanner sc) {
        System.out.print("Ingrese correo del estudiante a eliminar: ");
        String correo = sc.nextLine();

        String sql = "DELETE FROM estudiantes WHERE correo=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println(" Estudiante eliminado correctamente.");
            } else {
                System.out.println("No se encontró estudiante con ese correo.");
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar estudiante: " + e.getMessage());
        }
    }

    // 4. Consultar todos los estudiantes
    public void consultarTodos(Connection conn) {
        String sql = "SELECT * FROM estudiantes";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- LISTA DE ESTUDIANTES ---");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                        ", Nombre: " + rs.getString("nombre") +
                        ", Edad: " + rs.getInt("edad") +
                        ", Estado civil: " + rs.getString("estado_civil") +
                        ", correo: " + rs.getString("correo")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar estudiantes: " + e.getMessage());
        }
    }

    // 5. Consultar estudiante por correo
    public void consultarPorcorreo(Connection conn, Scanner sc) {
        System.out.print("Ingrese correo del estudiante: ");
        String correo = sc.nextLine();

        String sql = "SELECT * FROM estudiantes WHERE correo=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println(
                            "ID: " + rs.getInt("id") +
                            ", Nombre: " + rs.getString("nombre") +
                            ", Edad: " + rs.getInt("edad") +
                            ", Estado civil: " + rs.getString("estado_civil") +
                            ", correo: " + rs.getString("correo")
                    );
                } else {
                    System.out.println("No se encontró estudiante con ese email.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar estudiante: " + e.getMessage());
        }
    }
}
