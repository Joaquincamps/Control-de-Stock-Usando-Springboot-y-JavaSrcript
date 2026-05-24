package com.example.controlStockBackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.controlStockBackend.modelo.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{

}
