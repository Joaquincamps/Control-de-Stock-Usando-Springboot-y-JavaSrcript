package com.example.controlStockBackend.controlador;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.controlStockBackend.dto.ProductoDto;
import com.example.controlStockBackend.modelo.Producto;
import com.example.controlStockBackend.servicio.ProductoServicio;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/control")
public class ProductoController {

    @Autowired
    private ProductoServicio productoServicio;

    @PostMapping("/crear/producto")
    public ResponseEntity<Producto> crearProducto(@RequestBody ProductoDto productoDto) {
        return ResponseEntity.ok(productoServicio.crearProducto(productoDto));
    }

    @GetMapping("/listar/productos")
    public ResponseEntity<List<Producto>> listarProductos() {
        return ResponseEntity.ok(productoServicio.listarProductos());
    }

    @PostMapping("/aumentar/stock/{id}")
    public ResponseEntity<String> aumentarStock(@PathVariable Long id, @RequestBody Integer cantidad) {
        productoServicio.aumentarStock(id, cantidad);
        return ResponseEntity.ok("Aumento realizado");
    }

    @PostMapping("/reducir/stock/{id}")
    public ResponseEntity<String> reducirStock(@PathVariable Long id, @RequestBody Integer cantidad) {
        productoServicio.reducirStock(id, cantidad);
        return ResponseEntity.ok("Stock reducido correctamente");
    }
}
