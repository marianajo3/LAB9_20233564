package com.example.prueba9.daos;

import com.example.prueba9.DTOs.CarritoItemDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarritoItemDAO extends baseDao {

    public void anadirOActualizarCarrito(int idUsuario, int idProducto) throws SQLException {
        String sql = "INSERT INTO carrito_item (id_usuario, id_producto, cantidad) "
                + "VALUES (?, ?, 1) "
                + "ON DUPLICATE KEY UPDATE cantidad = cantidad + 1;";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setInt(2, idProducto);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al añadir al carrito: " + e.getMessage());
            throw e;
        }
    }

    public List<CarritoItemDTO> listarCarrito(int idUsuarioActual) {
        List<CarritoItemDTO> lista = new ArrayList<>();

        String sql = "SELECT "
                + "ci.id_item AS idItem, "
                + "p.id_producto AS idProducto, "
                + "p.nombre AS nombreProducto, "
                + "u.nombres AS nombreUsuario, "
                + "p.precio AS precioUnit, "
                + "ci.cantidad, "
                + "CAST((p.precio * ci.cantidad) AS DECIMAL(10,2)) AS subtotal "
                + "FROM carrito_item ci "
                + "INNER JOIN producto p ON ci.id_producto = p.id_producto "
                + "INNER JOIN usuario u ON ci.id_usuario = u.id_usuario "
                + "WHERE ci.id_usuario = ?;";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuarioActual);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CarritoItemDTO dto = new CarritoItemDTO();
                    dto.setIdItem(rs.getInt("idItem"));
                    dto.setIdProducto(rs.getInt("idProducto"));
                    dto.setNombreProducto(rs.getString("nombreProducto"));
                    dto.setNombreUsuario(rs.getString("nombreUsuario"));
                    dto.setPrecioUnit(rs.getBigDecimal("precioUnit"));
                    dto.setCantidad(rs.getInt("cantidad"));
                    dto.setSubtotal(rs.getBigDecimal("subtotal"));
                    lista.add(dto);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public <T> boolean crear(T entidad) throws Exception {
        throw new UnsupportedOperationException(
                "No se usa el método 'crear' en CarritoItemDAO. Usa anadirOActualizarCarrito()."
        );
    }

    @Override
    public boolean borrar(int id) throws Exception {
        throw new UnsupportedOperationException("El borrado de carrito no es un requerimiento del Lab 9.");
    }
}
