/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



public class MascotasDao {
    // Método para listar todas las mascotas
    public List<Mascotas> listar() {
        List<Mascotas> lista = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = ConexionDao.getConnection();
            String sql = "SELECT * FROM mascotas";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Mascotas m = new Mascotas();
                m.setId(rs.getInt("IDMascota"));
                m.setNombre(rs.getString("Nombre"));
                m.setEdad(rs.getInt("Edad"));
                m.setGenero(rs.getString("Genero"));
                lista.add(m);
            }
            System.out.println("Mascotas recuperadas en listar() " + lista.size());
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
        return lista;
    }
    public void guardar(Mascotas m) {
    Connection con = null;
    PreparedStatement ps = null;
    try {
        con = ConexionDao.getConnection();
        String sql = "INSERT INTO mascotas (nombre, edad, genero) VALUES (?, ?, ?)";
        System.out.println("Guardando mascota: " + m.getNombre() + ", " + m.getEdad() + ", " + m.getGenero());
        ps = con.prepareStatement(sql);
        ps.setString(1, m.getNombre());
        ps.setInt(2, m.getEdad());
        ps.setString(3, m.getGenero());
        ps.executeUpdate();
    } catch (Exception e) {
    } finally {
        try { if (ps != null) ps.close(); } catch(SQLException e) {}
        try { if (con != null) con.close(); } catch(SQLException e) {}
    }
}

}

