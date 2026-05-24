package com.example.controlStockBackend.servicio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.controlStockBackend.dto.ProductoDto;
import com.example.controlStockBackend.modelo.Producto;
import com.example.controlStockBackend.repositorio.ProductoRepository;

@Service
public class ProductoServicio {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto crearProducto(ProductoDto productoDto) {
        Producto productoNuevo = new Producto();
        productoNuevo.setStock(0);
        productoNuevo.setNombre(productoDto.getNombre());
        productoNuevo.setProveedor(productoDto.getProveedor());
        return productoRepository.save(productoNuevo);
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

    public void aumentarStock(Long id, Integer cantidad) {
        Producto producto = productoRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No se encontro el producto"));

        producto.setStock(producto.getStock() + cantidad);
        producto.setFechaDeMovimiento(LocalDate.now());
        productoRepository.save(producto);
    }

    public void reducirStock(Long id, Integer cantidad) {
        Producto producto = productoRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No se encontró el producto"));
        if (cantidad > producto.getStock()) {
            throw new RuntimeException("No se puede reducir el stock");
        }
        producto.setStock(producto.getStock() - cantidad);
        producto.setFechaDeMovimiento(LocalDate.now());
        productoRepository.save(producto);
    }
}
