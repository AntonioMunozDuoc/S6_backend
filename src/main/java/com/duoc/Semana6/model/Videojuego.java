package com.duoc.Semana6.model;

// 🔥 IMPORTS OBLIGATORIOS PARA LA BASE DE DATOS 🔥
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Videojuego {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Integer id;
    
    private String titulo;
    private int precio;
    private String plataforma;
    private boolean disponibilidad;

    //CONSTRUCTOR VACÍO OBLIGATORIO PARA JPA
    public Videojuego() {
    }

    // Constructor con todos los campos original
    public Videojuego(Integer id, String titulo, int precio, String plataforma, boolean disponibilidad) {
        this.id = id;
        this.titulo =  titulo;
        this.precio = precio;
        this.plataforma = plataforma;
        this.disponibilidad = disponibilidad;
    }

    // Getters y Setters
    public Integer getId(){
        return id;
    }

    public void setId (Integer id){
        this.id = id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo (String titulo){
        this.titulo = titulo;
    }

    public int getPrecio() { 
        return precio; 
    }

    public void setPrecio(int precio) { 
        this.precio = precio; 
    }

    public String getPlataforma() { 
        return plataforma; 
    }

    public void setPlataforma(String plataforma) {
         this.plataforma = plataforma; 
    }

    public boolean isDisponibilidad() { 
        return disponibilidad; 
    }

    public void setDisponibilidad(boolean d) { 
        this.disponibilidad = d;      
    }
}