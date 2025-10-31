package com.example.prueba9.beans;

import java.sql.Timestamp;

public class CarritoItem {
    private Integer id_item;
    private Integer id_usuario;
    private Integer id_producto;
    private Integer cantidad;
    private Timestamp agregadoEn;

    public Integer getId_item() {
        return id_item;
    }
    public void setId_item(Integer id_item) {
        this.id_item = id_item;
    }
    public Integer getId_usuario() {
        return id_usuario;
    }
    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }
    public Integer getId_producto() {
        return id_producto;
    }
    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }
    public Integer getCantidad() {
        return cantidad;
    }
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
    public Timestamp getAgregadoEn() {
        return agregadoEn;
    }
    public void setAgregadoEn(Timestamp agregadoEn) {
        this.agregadoEn = agregadoEn;
    }
}
