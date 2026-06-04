package dao;

import modelo.Categoria;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class CategoriaDAO {

    //insertar categoria
    public void insertar(Categoria c) {

        //sentencia sql que introduce un nombre y una descripcion
        String sql = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";


        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //introduce el nombre y la descripcion en la base de datos
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDescripcion());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //metodo para ver la lista de categorias que existen
    public List<Categoria> listar() {

        List<Categoria> lista = new ArrayList<>();

        //sentencia SELECT basica para ver todas las categorias
        String sql = "SELECT * FROM categoria";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                //se obtienen los datos de cada categoria
                lista.add(new Categoria(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}