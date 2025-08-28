import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Servicios {
    
        public void digitarEstudiante(Connection conn) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Digite su email: ");
        String email = scanner.nextLine();
        System.out.print("Digite su edad: ");
        int edad = Integer.parseInt(scanner.nextLine());
        System.out.print("Digite un estado civil SOLO entre ESTAS OPCIONES de forma IGUAL ('Soltero', 'Casado', 'Viudo', 'Union_libre', 'Divorciado'): ");
        String estadocivil = scanner.nextLine();

        String sql = "INSERT INTO estudiantes (nombre, apellido, email, edad, estadocivil) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, apellido);
            stmt.setString(3, email);
            stmt.setInt(4, edad);
            stmt.setString(5, estadocivil);
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Estudiante ingresado correctamente.");
            } else {
                System.out.println("No se ha podido agregar el estudiante.");
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
        }

    }

        public void actualizarEstudiante(Connection conn) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite el ID del estudiante a actualizar: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Nuevo apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Nueva edad: ");
        int edad = Integer.parseInt(scanner.nextLine());
        System.out.print("Nuevo estado civil (Soltero, Casado, Viudo, Union_libre, Divorciado): ");
        String estadocivil = scanner.nextLine();

        String sql = "UPDATE estudiantes SET nombre = ?, apellido = ?, edad = ?, estadocivil = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, apellido);
            stmt.setInt(3, edad);
            stmt.setString(4, estadocivil);
            stmt.setInt(5, id);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Estudiante actualizado correctamente.");
            } else {
                System.out.println("No se encontró un estudiante con ese ID.");
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
        }
    }

        public void eliminarEstudiante(Connection conn) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite el ID del estudiante a eliminar: ");
        int id = Integer.parseInt(scanner.nextLine());

        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Estudiante eliminado correctamente.");
            } else {
                System.out.println("No se encontró un estudiante con ese ID.");
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
        }
    }

    public void consultarEstudiantes(Connection conn) throws SQLException {
        String sql = "SELECT id, nombre, apellido, email, edad, estadocivil FROM estudiantes";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
            System.out.println("Listado de estudiantes:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String email = rs.getString("email");
                int edad = rs.getInt("edad");
                String estadoCivil = rs.getString("estadocivil");
                System.out.println("ID: " + id + ", Nombre: " + nombre + ", Apellido: " + apellido +
                                ", Email: " + email + ", Edad: " + edad + ", Estado Civil: " + estadoCivil);
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
        }
    }


    public void consultarEstudianteEmail(Connection conn) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite el email del estudiante a consultar: ");
        String email = scanner.nextLine();

        String sql = "SELECT id, nombre, apellido, email, edad, estadocivil FROM estudiantes WHERE email = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    String apellido = rs.getString("apellido");
                    int edad = rs.getInt("edad");
                    String estadoCivil = rs.getString("estadocivil");
                    System.out.println("ID: " + id + ", Nombre: " + nombre + ", Apellido: " + apellido +
                                    ", Email: " + email + ", Edad: " + edad + ", Estado Civil: " + estadoCivil);
                } else {
                    System.out.println("No se encontró un estudiante con ese email.");
                }
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
        }
    }



}
