package com.biblioteca.models;

import java.util.Date;

/**
 * Clase Prestamo - Gestiona los préstamos de libros
 */
public class Prestamo {
    // CODE SMELL: Campos públicos sin encapsulación
    public int id;
    public Usuario usuario;
    public Libro libro;
    public Date fechaPrestamo;
    public Date fechaDevolucionEsperada;
    public Date fechaDevolucionReal;
    public String estado; // "ACTIVO", "DEVUELTO", "VENCIDO"
    
    // CODE SMELL: Constructor sin validaciones
    public Prestamo(int id, Usuario usuario, Libro libro, Date fechaPrestamo, 
                    Date fechaDevolucionEsperada) {
        this.id = id;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
        this.estado = "ACTIVO";
    }
    
    // CODE SMELL: Cálculo de días complejo y repetitivo
    public int getDiasRestantes() {
        if (fechaDevolucionReal != null) {
            return 0;
        }
        Date hoy = new Date();
        long diff = fechaDevolucionEsperada.getTime() - hoy.getTime();
        int dias = (int) (diff / (1000 * 60 * 60 * 24));
        return dias;
    }
    
    // CODE SMELL: Magic numbers y lógica duplicada
    public double calcularMulta() {
        if (fechaDevolucionReal == null) {
            Date hoy = new Date();
            long diff = hoy.getTime() - fechaDevolucionEsperada.getTime();
            int diasRetraso = (int) (diff / (1000 * 60 * 60 * 24));
            if (diasRetraso > 0) {
                if (diasRetraso <= 7) {
                    return diasRetraso * 1.5;
                } else if (diasRetraso <= 15) {
                    return diasRetraso * 2.0;
                } else {
                    return diasRetraso * 3.0;
                }
            }
        } else {
            long diff = fechaDevolucionReal.getTime() - fechaDevolucionEsperada.getTime();
            int diasRetraso = (int) (diff / (1000 * 60 * 60 * 24));
            if (diasRetraso > 0) {
                if (diasRetraso <= 7) {
                    return diasRetraso * 1.5;
                } else if (diasRetraso <= 15) {
                    return diasRetraso * 2.0;
                } else {
                    return diasRetraso * 3.0;
                }
            }
        }
        return 0.0;
    }
    
    // CODE SMELL: Método que modifica múltiples estados sin validación
    public void registrarDevolucion() {
        fechaDevolucionReal = new Date();
        estado = "DEVUELTO";
        libro.disponible = true;
    }
    
    // CODE SMELL: Comparación de strings con ==
    public boolean estaVencido() {
        if (estado == "DEVUELTO") {
            return false;
        }
        return getDiasRestantes() < 0;
    }
}
