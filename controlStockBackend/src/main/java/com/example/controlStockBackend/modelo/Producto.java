package com.example.controlStockBackend.modelo;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre, proveedor;

    @Column(columnDefinition = "int default 0")
    private Integer stock;

    private LocalDate fechaDeMovimiento;

    public Producto() {

    }

    public Producto(String nombre, String proveedor) {
        this.nombre = nombre;
        this.proveedor = proveedor;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Integer getStock() {
        return this.stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public LocalDate getFechaDeMovimiento() {
        return this.fechaDeMovimiento;
    }

    public void setFechaDeMovimiento(LocalDate fechaDeMovimiento) {
        this.fechaDeMovimiento = fechaDeMovimiento;
    }

}
