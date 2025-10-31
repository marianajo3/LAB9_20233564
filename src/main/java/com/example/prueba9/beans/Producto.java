package com.example.prueba9.beans;

import java.math.BigDecimal;

public class Producto {
    private Integer id_producto;
    private Integer id_categoria;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;

    public BigDecimal getPrecio() {
        return precio;
    }
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    public Integer getId_categoria() {
        return id_categoria;
    }
    public void setId_categoria(Integer id_categoria) {
        this.id_categoria = id_categoria;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public Integer getId_producto() {
        return id_producto;
    }
    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public Integer getStock() {
            return stock;
    }
    public void setStock(Integer stock) {
        this.stock = stock;
    }
}

