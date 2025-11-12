package com.biblioteca.models;

import java.util.Date;

/**
 * Clase Libro - Contiene code smells intencionales para análisis SonarQube
 */
public class Libro {
    // CODE SMELL: Variables públicas (deberían ser private con getters/setters)
    public String titulo;
    public String autor;
    public String isbn;
    public int anioPublicacion;
    public boolean disponible;
    public String categoria;
    public int numeroPaginas;
    public Date fechaAdquisicion;
    
    // CODE SMELL: Constructor con muchos parámetros
    public Libro(String titulo, String autor, String isbn, int anioPublicacion, 
                 boolean disponible, String categoria, int numeroPaginas, Date fechaAdquisicion) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anioPublicacion = anioPublicacion;
        this.disponible = disponible;
        this.categoria = categoria;
        this.numeroPaginas = numeroPaginas;
        this.fechaAdquisicion = fechaAdquisicion;
    }
    
    // CODE SMELL: Método con lógica compleja y sin documentación
    public String getInfo() {
        String info = "";
        if (titulo != null) {
            info += "Título: " + titulo + "\n";
        }
        if (autor != null) {
            info += "Autor: " + autor + "\n";
        }
        if (isbn != null) {
            info += "ISBN: " + isbn + "\n";
        }
        info += "Año: " + anioPublicacion + "\n";
        info += "Categoría: " + categoria + "\n";
        info += "Páginas: " + numeroPaginas + "\n";
        info += "Estado: " + (disponible ? "Disponible" : "Prestado") + "\n";
        return info;
    }
    
    // CODE SMELL: Método que modifica estado sin validación
    public void cambiarDisponibilidad() {
        disponible = !disponible;
    }
    
    // CODE SMELL: Magic numbers
    public boolean esLibroGrande() {
        if (numeroPaginas > 500) {
            return true;
        }
        return false;
    }
    
    // CODE SMELL: Comparación de strings con ==
    public boolean esClasico() {
        Date fechaActual = new Date();
        int anioActual = fechaActual.getYear() + 1900;
        if (anioActual - anioPublicacion > 50) {
            return true;
        }
        return false;
    }
}
