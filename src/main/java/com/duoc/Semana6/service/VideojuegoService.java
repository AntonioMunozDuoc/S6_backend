package com.duoc.Semana6.service;

import com.duoc.Semana6.model.Videojuego;
import com.duoc.Semana6.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// [Fuente: Guía de Aprendizaje Semana 6 - Componentes en Spring]
@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    // Métodos de lectura (GET)
    public List<Videojuego> listarVideojuegos() {
        return videojuegoRepository.findAll();
    }

    public Videojuego buscarVideojuego(int id) {
        return videojuegoRepository.findById(id).orElse(null);
    }

    public List<Videojuego> buscarVideojuegoPorTitulo(String titulo) {
        return videojuegoRepository.findByTitulo(titulo);
    }

    public List<Videojuego> listarVideojuegosPorPlataforma(String plataforma) {
        return videojuegoRepository.findByPlataforma(plataforma);
    }

    
    public Videojuego guardarVideojuego(Videojuego videojuego) {
        return videojuegoRepository.save(videojuego);
    }
}