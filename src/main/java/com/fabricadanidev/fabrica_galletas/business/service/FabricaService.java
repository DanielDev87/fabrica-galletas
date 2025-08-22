package com.fabricadanidev.fabrica_galletas.business.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.fabricadanidev.fabrica_galletas.core.domain.Galleta;
import com.fabricadanidev.fabrica_galletas.core.domain.Ingrediente;
import com.fabricadanidev.fabrica_galletas.persistence.repository.GalletaRepository;
import com.fabricadanidev.fabrica_galletas.persistence.repository.IngredienteRepository;

@Service
public class FabricaService {
    private final GalletaRepository galletaRepository;
    private final IngredienteRepository ingredienteRepository;

    // Inyección de dependencias a través del constructor
    public FabricaService(GalletaRepository galletaRepository, IngredienteRepository ingredienteRepository) {
        this.galletaRepository = galletaRepository;
        this.ingredienteRepository = ingredienteRepository;
    }

    // Método para crear y guardar una nueva galleta
    public Galleta crearGalleta(Galleta galleta) {
        // Lógica de negocio adicional, si es necesaria
        return galletaRepository.save(galleta);
    }

    // Método para encontrar todas las galletas
    public List<Galleta> obtenerTodasLasGalletas() {
        return galletaRepository.findAll();
    }

    // Método para encontrar galletas por sabor
    public List<Galleta> obtenerGalletasPorSabor(String sabor) {
        return galletaRepository.findBySabor(sabor);
    }
    
    // Método para crear y guardar un nuevo ingrediente
    public Ingrediente crearIngrediente(Ingrediente ingrediente) {
        return ingredienteRepository.save(ingrediente);
    }

    // Método para encontrar todos los ingredientes
    public List<Ingrediente> obtenerTodosLosIngredientes() {
        return ingredienteRepository.findAll();
    }

}
