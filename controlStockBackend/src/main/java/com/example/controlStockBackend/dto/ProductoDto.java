package com.example.controlStockBackend.dto;

public class ProductoDto {

    private String nombre, proveedor;


    public ProductoDto() {
    }

    public ProductoDto(String nombre, String proveedor) {
        this.nombre = nombre;
        this.proveedor = proveedor;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProveedor() {
        return this.proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

}
