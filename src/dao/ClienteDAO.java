package dao;

import modelo.Cliente;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    //metodo para insertar un nuevo cliente
    public void insertar(Cliente c) {

        //sentencia sql para insertar los datos del cliente
        String sql = "INSERT INTO cliente (nombre_completo, telefono, email, direccion, carnet_conducir) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombreCompleto());
            ps.setString(2, c.getTelefono());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getDireccion());
            ps.setString(5, c.getCarnetConducir());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //metodo para mostrar los clientes que existen en la bd
    public List<Cliente> listar() {

        List<Cliente> lista = new ArrayList<>();

        //sentencia basica select
        String sql = "SELECT * FROM cliente";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                //muestra cada columna segun su nombre exacto en la bd
                lista.add(new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("direccion"),
                        rs.getString("carnet_conducir")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}