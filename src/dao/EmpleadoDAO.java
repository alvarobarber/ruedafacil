package dao;

import modelo.Empleado;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    //insertar nuevo empleado
    public void insertar(Empleado e) {

        //sentencia sql para introducir los parametros en la bd
        String sql = "INSERT INTO empleado (nombre_completo, telefono, email, cargo, oficina, turno, anios_experiencia) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getNombreCompleto());
            ps.setString(2, e.getTelefono());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getCargo());
            ps.setString(5, e.getOficina());
            ps.setString(6, e.getTurno());
            ps.setInt(7, e.getExperiencia());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    //lista de empleados existentes en la bd
    public List<Empleado> listar() {

        List<Empleado> lista = new ArrayList<>();

        String sql = "SELECT * FROM empleado";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                //obtiene los valores de cada columna mediante su nombre exacto en la base de datos
                lista.add(new Empleado(
                        rs.getInt("id"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("cargo"),
                        rs.getString("oficina"),
                        rs.getString("turno"),
                        rs.getInt("anios_experiencia")
                ));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return lista;
    }

    //este metodo accede a un empleado concreto buscandolo por su id
    public Empleado buscarPorId(int id) {

        /*sentencia sql filtrada por where,
        muestra los empleados con un id "x", al ser unico solo muestra 1
        */
        String sql = "SELECT * FROM empleado WHERE id=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Empleado(
                        rs.getInt("id"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("cargo"),
                        rs.getString("oficina"),
                        rs.getString("turno"),
                        rs.getInt("anios_experiencia")
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return null;
    }
}