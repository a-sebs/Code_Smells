package com.biblioteca.services;

import com.biblioteca.models.Usuario;
import com.biblioteca.models.Libro;
import com.biblioteca.models.Prestamo;
import java.util.ArrayList;
import java.util.Date;

/**
 * Servicio para gestionar préstamos - Contiene code smells
 */
public class PrestamoService {
    // CODE SMELL: Uso de ArrayList sin generics
    public ArrayList prestamos;
    private LibroService libroService;
    private UsuarioService usuarioService;
    
    // CODE SMELL: Variable estática compartida
    public static int contadorPrestamos = 0;
    
    public PrestamoService(LibroService libroService, UsuarioService usuarioService) {
        this.prestamos = new ArrayList();
        this.libroService = libroService;
        this.usuarioService = usuarioService;
    }
    
    // CODE SMELL: Método muy largo con múltiples responsabilidades
    public boolean realizarPrestamo(String isbn, String emailUsuario) {
        // Buscar libro
        Libro libro = libroService.buscarPorISBN(isbn, false);
        if (libro == null) {
            System.out.println("Error: Libro no encontrado");
            return false;
        }
        
        // Verificar disponibilidad
        if (!libro.disponible) {
            System.out.println("Error: Libro no disponible");
            return false;
        }
        
        // Buscar usuario
        Usuario usuario = usuarioService.buscarPorEmail(emailUsuario);
        if (usuario == null) {
            System.out.println("Error: Usuario no encontrado");
            return false;
        }
        
        // Verificar préstamos activos del usuario
        int prestamosActivos = 0;
        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo p = (Prestamo) prestamos.get(i);
            if (p.usuario.email.equals(emailUsuario) && p.estado.equals("ACTIVO")) {
                prestamosActivos++;
            }
        }
        
        // CODE SMELL: Magic numbers y lógica duplicada
        int maxPrestamos = 0;
        if (usuario.tipoUsuario.equals("ESTUDIANTE")) {
            maxPrestamos = 3;
        } else if (usuario.tipoUsuario.equals("PROFESOR")) {
            maxPrestamos = 10;
        } else if (usuario.tipoUsuario.equals("EXTERNO")) {
            maxPrestamos = 2;
        } else {
            maxPrestamos = 1;
        }
        
        if (prestamosActivos >= maxPrestamos) {
            System.out.println("Error: Usuario ha alcanzado el máximo de préstamos");
            return false;
        }
        
        // Crear préstamo
        Date hoy = new Date();
        Date devolucion = new Date();
        // CODE SMELL: Magic number - 14 días
        devolucion.setTime(hoy.getTime() + (14 * 24 * 60 * 60 * 1000));
        
        contadorPrestamos++;
        Prestamo nuevoPrestamo = new Prestamo(contadorPrestamos, usuario, libro, 
                                              hoy, devolucion);
        prestamos.add(nuevoPrestamo);
        
        libro.disponible = false;
        
        System.out.println("Préstamo realizado exitosamente");
        System.out.println("Fecha de devolución: " + devolucion);
        return true;
    }
    
    // CODE SMELL: Método con lógica duplicada
    public boolean devolverLibro(int idPrestamo) {
        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo prestamo = (Prestamo) prestamos.get(i);
            if (prestamo.id == idPrestamo) {
                if (prestamo.estado.equals("DEVUELTO")) {
                    System.out.println("Error: El libro ya fue devuelto");
                    return false;
                }
                
                prestamo.registrarDevolucion();
                
                // CODE SMELL: Lógica de cálculo repetida
                double multa = prestamo.calcularMulta();
                if (multa > 0) {
                    System.out.println("Multa a pagar: $" + multa);
                }
                
                System.out.println("Devolución registrada exitosamente");
                return true;
            }
        }
        
        System.out.println("Error: Préstamo no encontrado");
        return false;
    }
    
    // CODE SMELL: Método que retorna ArrayList sin tipo
    public ArrayList obtenerPrestamosActivos() {
        ArrayList activos = new ArrayList();
        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo prestamo = (Prestamo) prestamos.get(i);
            if (prestamo.estado.equals("ACTIVO")) {
                activos.add(prestamo);
            }
        }
        return activos;
    }
    
    // CODE SMELL: Método con parámetros no usados
    public void imprimirEstadisticas(boolean detallado, String filtro) {
        System.out.println("=== ESTADÍSTICAS DE PRÉSTAMOS ===");
        System.out.println("Total préstamos: " + contadorPrestamos);
        
        int activos = 0;
        int devueltos = 0;
        int vencidos = 0;
        
        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo p = (Prestamo) prestamos.get(i);
            if (p.estado.equals("ACTIVO")) {
                activos++;
                if (p.estaVencido()) {
                    vencidos++;
                }
            } else if (p.estado.equals("DEVUELTO")) {
                devueltos++;
            }
        }
        
        System.out.println("Activos: " + activos);
        System.out.println("Devueltos: " + devueltos);
        System.out.println("Vencidos: " + vencidos);
    }
}
