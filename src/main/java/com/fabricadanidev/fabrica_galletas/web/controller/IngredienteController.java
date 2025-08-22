package com.fabricadanidev.fabrica_galletas.web.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fabricadanidev.fabrica_galletas.business.service.FabricaService;
import com.fabricadanidev.fabrica_galletas.core.domain.Ingrediente;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredienteController {
    private final FabricaService fabricaService;

    public IngredienteController(FabricaService fabricaService) {
        this.fabricaService = fabricaService;
    }

    // Endpoint para crear un nuevo ingrediente
    @PostMapping
    public ResponseEntity<Ingrediente> crearIngrediente(@RequestBody Ingrediente ingrediente) {
        Ingrediente nuevoIngrediente = fabricaService.crearIngrediente(ingrediente);
        return new ResponseEntity<>(nuevoIngrediente, HttpStatus.CREATED);
    }
    
    // Endpoint para obtener todos los ingredientes
    @GetMapping
    public ResponseEntity<List<Ingrediente>> obtenerTodosLosIngredientes() {
        List<Ingrediente> ingredientes = fabricaService.obtenerTodosLosIngredientes();
        return new ResponseEntity<>(ingredientes, HttpStatus.OK);
    }

}
