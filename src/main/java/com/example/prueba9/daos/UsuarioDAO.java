package com.example.prueba9.daos;

import com.example.prueba9.beans.Usuario;
import java.sql.*;

public class UsuarioDAO extends baseDao {

    public Usuario getUsuarioByEmail(String email) {
        Usuario usuario = null;
        String sql = "SELECT id_usuario, nombres, password_hash, estado FROM usuario WHERE email = ?";

        try (
                Connection conn = getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();

                    usuario.setId_usuario(rs.getInt("id_usuario"));
                    usuario.setNombres(rs.getString("nombres"));
                    usuario.setPassword_hash(rs.getString("password_hash"));
                    usuario.setEstado(rs.getString("estado"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    @Override
    public <T> boolean crear(T entidad) throws Exception {
        throw new UnsupportedOperationException("Crear no implementado en UsuarioDAO.");
    }

    @Override
    public boolean borrar(int id) throws Exception {
        throw new UnsupportedOperationException("Borrar no implementado en UsuarioDAO.");
    }
}