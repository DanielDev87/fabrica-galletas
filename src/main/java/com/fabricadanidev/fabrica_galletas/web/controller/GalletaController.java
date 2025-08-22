package com.fabricadanidev.fabrica_galletas.web.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fabricadanidev.fabrica_galletas.business.service.FabricaService;
import com.fabricadanidev.fabrica_galletas.core.domain.Galleta;

@RestController
@RequestMapping("/api/galletas")
public class GalletaController {
    private final FabricaService fabricaService;

    // Inyección de dependencias del servicio
    public GalletaController(FabricaService fabricaService) {
        this.fabricaService = fabricaService;
    }

    // Endpoint para crear una nueva galleta (POST)
    @PostMapping
    public ResponseEntity<Galleta> crearGalleta(@RequestBody Galleta galleta) {
        Galleta nuevaGalleta = fabricaService.crearGalleta(galleta);
        return new ResponseEntity<>(nuevaGalleta, HttpStatus.CREATED);
    }

    // Endpoint para obtener todas las galletas (GET)
    @GetMapping
    public ResponseEntity<List<Galleta>> obtenerTodasLasGalletas() {
        List<Galleta> galletas = fabricaService.obtenerTodasLasGalletas();
        return new ResponseEntity<>(galletas, HttpStatus.OK);
    }

    // Endpoint para obtener galletas por sabor (GET con PathVariable)
    @GetMapping("/{sabor}")
    public ResponseEntity<List<Galleta>> obtenerGalletasPorSabor(@PathVariable String sabor) {
        List<Galleta> galletas = fabricaService.obtenerGalletasPorSabor(sabor);
        if (galletas.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(galletas, HttpStatus.OK);
    }

}
