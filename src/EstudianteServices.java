import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EstudianteServices {

    public void obtenerNumeroEstudiantes(Connection conn) throws SQLException {
        String sql = "SELECT * FROM testdb.estudiantes";
        var stm = conn.prepareStatement(sql);
        ResultSet rs = stm.executeQuery();
        int cont = 0;
        while (rs.next()) {
            System.out.print(".");
            cont++;
        }
        System.out.println("Cantidad de registros encontrados " + cont);
    }

    public void insertarEstudiante(Connection conn) throws SQLException {
        String sql = "INSERT INTO testdb.estudiantes (nombre, apellido, correo, edad, estado_civil) " +
                     "VALUES ('Ivan', 'Duque', 'ivan.duque@example.com', 45, 'soltero')";
        var stm = conn.prepareStatement(sql);
        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro insertado de forma correcta");
        } else {
            System.out.println("Error en inserción");
        }
    }

    public void actualizarEstudiante(Connection conn) throws SQLException {
        String sql = "UPDATE testdb.estudiantes SET estado_civil='viudo' WHERE id=4";
        var stm = conn.prepareStatement(sql);
        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro actualizado de forma correcta");
        } else {
            System.out.println("Error en la actualización");
        }
    }

    public void eliminarEstudiante(Connection conn) throws SQLException {
        String sql = "DELETE FROM testdb.estudiantes WHERE id=6";
        var stm = conn.prepareStatement(sql);
        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro eliminado de forma correcta");
        } else {
            System.out.println("Error en la eliminación");
        }
    }

    public void insertarEstudianteConValores(Connection conn) throws SQLException {
        Scanner in = new Scanner(System.in);
        System.out.println("Digite nombre del estudiante: ");
        String nombre = in.nextLine();
        System.out.println("Digite apellido del estudiante: ");
        String apellido = in.nextLine();
        System.out.println("Digite correo del estudiante: ");
        String correo = in.nextLine();
        System.out.println("Digite edad del estudiante: ");
        int edad = in.nextInt();
        in.nextLine(); // limpiar buffer
        System.out.println("Digite el estado civil del estudiante: ");
        String estadoCivil = in.nextLine();

        String sql = "INSERT INTO testdb.estudiantes (nombre, apellido, correo, edad, estado_civil) VALUES (?,?,?,?,?)";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, nombre);
        stm.setString(2, apellido);
        stm.setString(3, correo);
        stm.setInt(4, edad);
        stm.setString(5, estadoCivil);

        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro insertado de forma correcta");
        } else {
            System.out.println("Fallo en la inserción");
        }
        in.close();
    }

    public void actualizarEstudianteConValores(Connection conn) throws SQLException {
        Scanner in = new Scanner(System.in);
        System.out.println("Digite el nuevo estado civil: ");
        String estadoCivil = in.nextLine();
        System.out.println("Digite el ID del estudiante a actualizar: ");
        int id = in.nextInt();

        String sql = "UPDATE testdb.estudiantes SET estado_civil=? WHERE id=?";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, estadoCivil);
        stm.setInt(2, id);

        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro actualizado de forma correcta");
        } else {
            System.out.println("Fallo en la actualización");
        }
        in.close();
    }

    public void eliminarEstudianteConValores(Connection conn) throws SQLException {
        Scanner in = new Scanner(System.in);
        System.out.print("Digite el id del estudiante a eliminar: ");
        int id = in.nextInt();

        String sql = "DELETE FROM testdb.estudiantes WHERE id=?";
        var stm = conn.prepareStatement(sql);
        stm.setInt(1, id);

        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro eliminado");
        } else {
            System.out.println("Eliminación fallida");
        }
        in.close();
    }

    public void obtenerEstudiantesConValores(Connection conn) throws SQLException {
        String sql = "SELECT * FROM testdb.estudiantes";
        var stm = conn.prepareStatement(sql);
        ResultSet rs = stm.executeQuery();
        while (rs.next()) {
            int id = rs.getInt("id");
            String nombre = rs.getString("nombre");
            String apellido = rs.getString("apellido");
            String correo = rs.getString("correo");
            int edad = rs.getInt("edad");
            String estadoCivil = rs.getString("estado_civil");
            System.out.println(String.format("ID: %d | Nombre completo: %s %s | Correo: %s | Edad: %d | Estado civil: %s",
                    id, nombre, apellido, correo, edad, estadoCivil));
        }
        System.out.println("Consulta finalizada");
    }
}
