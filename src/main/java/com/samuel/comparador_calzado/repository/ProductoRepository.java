package com.samuel.comparador_calzado.repository;

import com.samuel.comparador_calzado.model.Categoria;
import com.samuel.comparador_calzado.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByMarcaIgnoreCaseAndModeloIgnoreCase(String marca, String modelo);

    List<Producto> findByCategoria(Categoria categoria);
}