package dao;

import modelo.Alquiler;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlquilerDAO {

    //Conexion a la base de datos
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ruedafacil",
                "root",
                "Amg.200710"
        );
    }


    //Metodo para crear alquiler
    public void insertar(Alquiler a) {

        //sentencia sql para introducir los valores necesarios
        String sql = "INSERT INTO alquiler " +
                "(fecha_inicio, fecha_devolucion_prevista, precio_total, estado_contrato, cliente_id, empleado_id, vehiculo_matricula) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";


        //try-catch para que no se rompa el programa en caso de error
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //Se selecciona la fecha al instante
            ps.setDate(1, new java.sql.Date(a.getFechaInicio().getTime()));

            ps.setDate(2, new java.sql.Date(a.getFechaDevolucionPrevista().getTime()));

            ps.setDouble(3, a.getPrecioTotal());
            ps.setString(4, a.getEstadoContrato());

            //Al ser integer se declara como Object
            ps.setObject(5, a.getClienteId());
            ps.setObject(6, a.getEmpleadoId());
            ps.setString(7, a.getVehiculoMatricula());

            ps.executeUpdate();

        //en el caso en el que exista un error, lo muestra
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Muestra el historial de alquileres del cliente
    public List<Alquiler> historialPorCliente(int clienteId) {

        List<Alquiler> lista = new ArrayList<>();

        /* Sentencia SQL para acceder a los clientes cun un id "x", al
        ser único el id, solo accedera a un cliente */
        String sql = "SELECT * FROM alquiler WHERE cliente_id = ?";


        //Uso de try catch para evitar que el programa se rompa en caso de error
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clienteId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Alquiler a = new Alquiler();

                //Recibe los valores de la base de datos
                a.setId(rs.getInt("id"));
                a.setFechaInicio(rs.getDate("fecha_inicio"));
                a.setFechaDevolucionPrevista(rs.getDate("fecha_devolucion_prevista"));
                a.setPrecioTotal(rs.getDouble("precio_total"));
                a.setEstadoContrato(rs.getString("estado_contrato"));
                a.setClienteId(rs.getInt("cliente_id"));
                a.setEmpleadoId(rs.getInt("empleado_id"));
                a.setVehiculoMatricula(rs.getString("vehiculo_matricula"));

                lista.add(a);
            }

        //catch en caso de error
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}