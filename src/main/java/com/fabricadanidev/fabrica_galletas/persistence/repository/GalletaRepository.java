package com.fabricadanidev.fabrica_galletas.persistence.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.fabricadanidev.fabrica_galletas.core.domain.Galleta;

@Repository
public interface GalletaRepository extends JpaRepository<Galleta, Long>{
    // Método para encontrar galletas por sabor
    List<Galleta> findBySabor(String sabor);

}
