/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Configuracion.ConexionLocal;
import Models.ModelPersona;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControllerPersona {

   public boolean insertar(ModelPersona p) {
    String sql = "INSERT INTO Persona (nombre_p, cantidad, precio, pais, rol_id, profesion) VALUES (?, ?, ?, ?, ?, ?)";
    try (Connection conn = ConexionLocal.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, p.getNombre());
        ps.setInt(2, p.getCantidad());
        ps.setDouble(3, p.getPrecio());
        ps.setString(4, p.getPais());
        ps.setInt(5, p.getRol_id());
        ps.setString(6, p.getProfesion());

        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}

    public List<ModelPersona> listar() {
    List<ModelPersona> lista = new ArrayList<>();
    String sql = "SELECT id, nombre_p, cantidad, precio, pais, profesion, rol_id FROM Persona";

    try (Connection conn = ConexionLocal.getConnection();
         Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            ModelPersona p = new ModelPersona();
            p.setId(rs.getInt("id"));
            p.setNombre(rs.getString("nombre_p"));
            p.setCantidad(rs.getInt("cantidad"));
            p.setPrecio(rs.getDouble("precio"));
            p.setPais(rs.getString("pais"));
            p.setProfesion(rs.getString("profesion"));
            p.setRol_id(rs.getInt("rol_id"));
            
            lista.add(p);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return lista;
}


    public boolean actualizar(ModelPersona p) {
        String sql = "UPDATE Persona SET nombre_p = ?, Cantidad = ?, Precio = ?, pais = ?, profesion = ?, rol_id = ? WHERE id = ?";
        try (Connection conn = ConexionLocal.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNombre());
stmt.setInt(2, p.getCantidad());
stmt.setDouble(3, p.getPrecio());
stmt.setString(4, p.getPais());      // ✅ Agregado
stmt.setString(5, p.getProfesion()); // ✅ Corregido índice
stmt.setInt(6, p.getRol_id());       // ✅ Corregido índice
stmt.setInt(7, p.getId());           // ✅ Corregido índice

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Persona WHERE id = ?";
        try (Connection conn = ConexionLocal.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ModelPersona buscarPorNombre(String nombre) {
    String sql = "SELECT * FROM Persona WHERE nombre_p LIKE ? LIMIT 1";
    try (Connection conn = ConexionLocal.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, "%" + nombre + "%");
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            ModelPersona p = new ModelPersona();
            p.setId(rs.getInt("id"));
            p.setNombre(rs.getString("nombre_p"));
            p.setCantidad(rs.getInt("Cantidad"));
            p.setPrecio(rs.getDouble("Precio"));
            
            p.setPais(rs.getString("pais"));
            p.setProfesion(rs.getString("profesion"));
            p.setRol_id(rs.getInt("rol_id"));
            return p;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null; // no encontrado
}
}