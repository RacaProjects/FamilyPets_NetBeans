/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FundacionDao {
    public List<Fundacion> listar() {
        List<Fundacion> lista = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = ConexionDao.getConnection();
            String sql = "SELECT * FROM fundacion";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Fundacion f = new Fundacion();
                f.setIdFundacion(rs.getInt("IDFundacion"));
                f.setNombre(rs.getString("Nombre"));
                f.setDireccion(rs.getString("Direccion"));
                f.setRut(rs.getString("RUT"));
                lista.add(f);
            }
            System.out.println("Fundaciones recuperadas: " + lista.size());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
        return lista;
    }

    public void guardar(Fundacion f) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = ConexionDao.getConnection();
            String sql = "INSERT INTO fundacion (Nombre, Direccion, RUT) VALUES (?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, f.getNombre());
            ps.setString(2, f.getDireccion());
            ps.setString(3, f.getRut());
            ps.executeUpdate();
            System.out.println("Guardada fundacion: " + f.getNombre());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch(Exception e) {}
            try { if (con != null) con.close(); } catch(Exception e) {}
        }
    }
}

