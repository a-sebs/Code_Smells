package com.biblioteca.services;

import com.biblioteca.models.Libro;
import java.util.ArrayList;
import java.util.Date;

/**
 * Servicio para gestionar libros - Contiene code smells
 */
public class LibroService {
    // CODE SMELL: ArrayList sin tipo específico y público
    public ArrayList libros = new ArrayList();
    
    // CODE SMELL: Variable estática mutable
    public static int contadorLibros = 0;
    
    public LibroService() {
        libros = new ArrayList();
    }
    
    // CODE SMELL: Método largo con múltiples responsabilidades
    public boolean agregarLibro(String titulo, String autor, String isbn, 
                                int anio, String categoria, int paginas) {
        // Validaciones sin extraer a método
        if (titulo == null || titulo.length() == 0) {
            System.out.println("Error: Título vacío");
            return false;
        }
        if (autor == null || autor.length() == 0) {
            System.out.println("Error: Autor vacío");
            return false;
        }
        if (isbn == null || isbn.length() == 0) {
            System.out.println("Error: ISBN vacío");
            return false;
        }
        
        // CODE SMELL: Lógica de negocio mezclada con presentación
        for (int i = 0; i < libros.size(); i++) {
            Libro l = (Libro) libros.get(i);
            if (l.isbn.equals(isbn)) {
                System.out.println("Error: ISBN duplicado");
                return false;
            }
        }
        
        // Crear libro
        Libro nuevoLibro = new Libro(titulo, autor, isbn, anio, true, 
                                     categoria, paginas, new Date());
        libros.add(nuevoLibro);
        contadorLibros++;
        
        System.out.println("Libro agregado exitosamente");
        System.out.println("Total de libros: " + contadorLibros);
        return true;
    }
    
    // CODE SMELL: Método con parámetro no usado
    public Libro buscarPorISBN(String isbn, boolean ignorar) {
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = (Libro) libros.get(i);
            // CODE SMELL: Comparación case-sensitive
            if (libro.isbn == isbn) {
                return libro;
            }
        }
        return null;
    }
    
    // CODE SMELL: Búsqueda ineficiente
    public ArrayList buscarPorAutor(String autor) {
        ArrayList resultado = new ArrayList();
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = (Libro) libros.get(i);
            if (libro.autor.toLowerCase().contains(autor.toLowerCase())) {
                resultado.add(libro);
            }
        }
        return resultado;
    }
    
    // CODE SMELL: Método que imprime directamente (acoplamiento con consola)
    public void imprimirTodosLosLibros() {
        System.out.println("=== LISTA DE LIBROS ===");
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = (Libro) libros.get(i);
            System.out.println(libro.getInfo());
            System.out.println("---");
        }
    }
    
    // CODE SMELL: Lógica duplicada con buscarPorISBN
    public boolean eliminarLibro(String isbn) {
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = (Libro) libros.get(i);
            if (libro.isbn.equals(isbn)) {
                libros.remove(i);
                contadorLibros--;
                return true;
            }
        }
        return false;
    }
    
    // CODE SMELL: Método vacío/sin implementar
    public void generarReporte() {
        // TODO: Implementar generación de reporte
    }
}
