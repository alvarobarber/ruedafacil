package main;

import util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Main {

    public static void main(String[] args) {

        try {
            Connection con = ConexionBD.getConnection();

            String sql = "DELETE FROM cliente WHERE dni = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "12345678A");

            int filas = ps.executeUpdate();

            System.out.println("✔ Filas eliminadas: " + filas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}