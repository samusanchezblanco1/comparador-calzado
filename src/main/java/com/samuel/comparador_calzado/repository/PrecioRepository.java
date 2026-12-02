package com.samuel.comparador_calzado.repository;

import com.samuel.comparador_calzado.model.Precio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrecioRepository extends JpaRepository<Precio, Long> {

    List<Precio> findByProductoIdOrderByFechaRegistroDesc(Long productoId);

    Optional<Precio> findFirstByProductoIdAndTiendaIdOrderByFechaRegistroDesc(Long productoId, Long tiendaId);
}