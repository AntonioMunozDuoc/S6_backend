package com.duoc.Semana6.controller;

import com.duoc.Semana6.model.Videojuego;
import com.duoc.Semana6.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

// [Fuente: Guía de Aprendizaje Semana 6 - Uso de RESTful Web Services en Spring]
@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    // 1. Listar todos los videojuegos
    @GetMapping
    public List<Videojuego> listarTodos() {
        return videojuegoService.listarVideojuegos();
    }

    // 2. Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> buscarPorId(@PathVariable int id) {
        Videojuego videojuego = videojuegoService.buscarVideojuego(id);
        if (videojuego != null) {
            return ResponseEntity.ok(videojuego);
        }
        return ResponseEntity.notFound().build(); // Retorna 404 si no existe
    }

    // 3. Buscar por Título
    @GetMapping("/titulo/{titulo}")
    public List<Videojuego> buscarPorTitulo(@PathVariable String titulo) {
        return videojuegoService.buscarVideojuegoPorTitulo(titulo);
    }

    // 4. Filtrar por Plataforma
    @GetMapping("/plataforma/{plataforma}")
    public List<Videojuego> buscarPorPlataforma(@PathVariable String plataforma) {
        return videojuegoService.listarVideojuegosPorPlataforma(plataforma);
    }
    
    // Método auxiliar para poblar la base de datos temporal
    @PostMapping
    public Videojuego guardarVideojuego(@RequestBody Videojuego videojuego) {
        // Asumiendo que agregas el método save en tu Service, o llamas directo al repo.
        return videojuegoService.guardarVideojuego(videojuego); // *Requiere crear este método en el Service
    }
}