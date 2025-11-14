package com.sena.proyecto.dao;

import com.sena.proyecto.model.Usuario;
import com.sena.proyecto.util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // INSERTAR usuario - MÉTODO POST
    public boolean insertarUsuario(Usuario u) {
        String sql = "INSERT INTO usuarios(nombre, apellido, email, password, rol, estado) VALUES(?,?,?,?,?,?)";
        
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPassword());
            ps.setString(5, u.getRol());
            ps.setBoolean(6, u.isEstado());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error insertando: " + e.getMessage());
            return false;
        }
    }

    // LISTAR usuarios - MÉTODO GET
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Usuario u = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("rol"),
                    rs.getBoolean("estado")
                );
                lista.add(u);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error listando: " + e.getMessage());
        }
        return lista;
    }

    // ACTUALIZAR usuario - MÉTODO POST
    public boolean actualizarUsuario(Usuario u) {
        String sql = "UPDATE usuarios SET nombre=?, apellido=?, email=?, password=?, rol=?, estado=? WHERE id=?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPassword());
            ps.setString(5, u.getRol());
            ps.setBoolean(6, u.isEstado());
            ps.setInt(7, u.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error actualizando: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR usuario - MÉTODO GET/POST
    public boolean eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error eliminando: " + e.getMessage());
            return false;
        }
    }

    // BUSCAR por ID - MÉTODO GET
    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        Usuario u = null;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                u = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("rol"),
                    rs.getBoolean("estado")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Error buscando: " + e.getMessage());
        }
        return u;
    }
}