package com.grupo1.api_inventario.Repository;

import com.grupo1.api_inventario.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}