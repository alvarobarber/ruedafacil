package dao;

import modelo.Vehiculo;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    //metodo para insertar un nuevo vehiculo en la bd
    public void insertar(Vehiculo v) {

        //sentencia insert para asignar a las columnas los valores establecidos en la consola
        String sql = "INSERT INTO vehiculo (matricula, marca, modelo, anio_fabricacion, tipo_combustible, num_plazas, precio_por_dia, estado, categoria_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getMatricula());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setInt(4, v.getAnioFabricacion());
            ps.setString(5, v.getTipoCombustible());
            ps.setInt(6, v.getNumPlazas());
            ps.setDouble(7, v.getPrecioPorDia());
            ps.setString(8, v.getEstado());
            ps.setInt(9, v.getCategoriaId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //metodo para listar todos los vehiculos de la bd
    public List<Vehiculo> listar() {

        List<Vehiculo> lista = new ArrayList<>();

        //sentencia SELECT muy basica
        String sql = "SELECT * FROM vehiculo";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                lista.add(new Vehiculo(
                        rs.getString("matricula"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio_fabricacion"),
                        rs.getString("tipo_combustible"),
                        rs.getInt("num_plazas"),
                        rs.getDouble("precio_por_dia"),
                        rs.getString("estado"),
                        rs.getInt("categoria_id")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    /*sentencia update para editar la información de un vehículo concreto segun
    su matricula (WHERE matricula = ?)
    */
    public void actualizar(Vehiculo v) {

        String sql = "UPDATE vehiculo SET marca=?, modelo=?, anio_fabricacion=?, tipo_combustible=?, num_plazas=?, precio_por_dia=?, estado=?, categoria_id=? WHERE matricula=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getMarca());
            ps.setString(2, v.getModelo());
            ps.setInt(3, v.getAnioFabricacion());
            ps.setString(4, v.getTipoCombustible());
            ps.setInt(5, v.getNumPlazas());
            ps.setDouble(6, v.getPrecioPorDia());
            ps.setString(7, v.getEstado());
            ps.setInt(8, v.getCategoriaId());
            ps.setString(9, v.getMatricula());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*al igual que se puede actualizar un coche, se puede
    eliminar de la misma manera, segun su matricula (sentencia DELETE basica)*/
    public boolean eliminar(String matricula) {

        String sql = "DELETE FROM vehiculo WHERE matricula=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, matricula);

            int filas = ps.executeUpdate();

            return filas > 0;


        /*este primer catch hace que si detecta un error interno en la bd devuelva false,
        y se escriba que no se puede eliminar vehiculos que estan en un alquile, cualquier otro
        tip de error, irá al siguiente catch*/
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("❌ No se puede eliminar: el vehículo tiene alquileres asociados");
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //muestra los vehiculos en cada categoria
    public List<Vehiculo> listarPorCategoria(int categoriaId) {

        List<Vehiculo> lista = new ArrayList<>();

        /*selecciona la categoria los vehiculos pertenecientes a una categoria
        mediante la clave foranea que la relaciona.
        Al aperecer listadas, cuando se seleccione la categoria en el menu,
        se seleccionara automaticamente el id de dicha categoria sin necesidad
        de mostrarlo en la consola, cosa que quedaría mal visualmente*/

        String sql = "SELECT * FROM vehiculo WHERE categoria_id=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, categoriaId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                lista.add(new Vehiculo(
                        rs.getString("matricula"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio_fabricacion"),
                        rs.getString("tipo_combustible"),
                        rs.getInt("num_plazas"),
                        rs.getDouble("precio_por_dia"),
                        rs.getString("estado"),
                        rs.getInt("categoria_id")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    //actualiza el precio diario del alquiler del coche seleccionandolo por su matricula
    public void actualizarPrecioEstado(String matricula, double precio, String estado) {

        /*sentencia update donde elije a los vehiculos con matricula "x", al
        ser unica, solo existira uno en toda la base de datos*/

        String sql = "UPDATE vehiculo SET precio_por_dia=?, estado=? WHERE matricula=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, precio);
            ps.setString(2, estado);
            ps.setString(3, matricula);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}