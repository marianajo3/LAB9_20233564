package com.example.prueba9.daos;

import com.example.prueba9.DTOs.ProductoCreacionDTO;
import com.example.prueba9.DTOs.ProductoListadoDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO extends baseDao {

    @Override
    public <T> boolean crear(T entidad) throws Exception {
        if (!(entidad instanceof ProductoCreacionDTO)) {
            throw new IllegalArgumentException("Tipo de entidad inválido para la creación de producto.");
        }
        ProductoCreacionDTO dto = (ProductoCreacionDTO) entidad;

        String sql = "INSERT INTO producto (id_categoria, nombre, descripcion, precio, stock) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dto.getIdCategoria());
            ps.setString(2, dto.getNombre());
            ps.setString(3, dto.getDescripcion());
            ps.setBigDecimal(4, dto.getPrecio());
            ps.setInt(5, dto.getStock());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ProductoListadoDTO> listarProductos(int idUsuarioActual) {
        List<ProductoListadoDTO> lista = new ArrayList<>();

        String sql = "SELECT " +
                "p.id_producto AS id, " +
                "p.nombre, " +
                "c.nombre AS categoriaNombre, " +
                "p.precio, " +
                "(p.stock - COALESCE(ci.cantidad_en_carrito, 0)) AS stock " +
                "FROM " +
                "producto p " +
                "INNER JOIN " +
                "categoria c ON p.id_categoria = c.id_categoria " +
                "LEFT JOIN " +
                "( " +
                "SELECT " +
                "id_producto, " +
                "SUM(cantidad) AS cantidad_en_carrito " +
                "FROM " +
                "carrito_item " +
                "WHERE " +
                "id_usuario = ? " +
                "GROUP BY " +
                "id_producto " +
                ") ci ON p.id_producto = ci.id_producto";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuarioActual);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProductoListadoDTO dto = new ProductoListadoDTO();
                    dto.setId(rs.getInt("id"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setCategoriaNombre(rs.getString("categoriaNombre"));
                    dto.setPrecio(rs.getBigDecimal("precio"));
                    dto.setStock(rs.getInt("stock"));
                    lista.add(dto);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public boolean borrar(int id) throws Exception {
        throw new UnsupportedOperationException("El borrado de producto no es un requerimiento del Lab 9.");
    }
}