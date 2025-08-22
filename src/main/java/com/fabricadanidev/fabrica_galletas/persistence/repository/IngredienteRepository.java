package com.fabricadanidev.fabrica_galletas.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fabricadanidev.fabrica_galletas.core.domain.Ingrediente;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long>{

}
