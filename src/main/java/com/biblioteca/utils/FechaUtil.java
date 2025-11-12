package com.biblioteca.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utilidad para formatear fechas - Contiene code smells
 */
public class FechaUtil {
    // CODE SMELL: Variable estática mutable
    public static SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
    
    // CODE SMELL: Método estático que accede a variable mutable compartida
    public static String formatearFecha(Date fecha) {
        if (fecha == null) {
            return "";
        }
        return formato.format(fecha);
    }
    
    // CODE SMELL: Magic numbers y cálculo repetitivo
    public static long calcularDiferenciaDias(Date fecha1, Date fecha2) {
        if (fecha1 == null || fecha2 == null) {
            return 0;
        }
        long diff = fecha2.getTime() - fecha1.getTime();
        long dias = diff / (1000 * 60 * 60 * 24);
        return dias;
    }
    
    // CODE SMELL: Método que retorna null
    public static Date parsearFecha(String fechaStr) {
        try {
            return formato.parse(fechaStr);
        } catch (Exception e) {
            System.out.println("Error al parsear fecha: " + e.getMessage());
            return null;
        }
    }
    
    // CODE SMELL: Lógica duplicada con calcularDiferenciaDias
    public static boolean esAntiguo(Date fecha, int diasLimite) {
        Date hoy = new Date();
        long diff = hoy.getTime() - fecha.getTime();
        long dias = diff / (1000 * 60 * 60 * 24);
        if (dias > diasLimite) {
            return true;
        }
        return false;
    }
    
    // CODE SMELL: Método con catch vacío
    public static Date sumarDias(Date fecha, int dias) {
        try {
            Date nuevaFecha = new Date();
            long tiempo = fecha.getTime() + (dias * 24 * 60 * 60 * 1000);
            nuevaFecha.setTime(tiempo);
            return nuevaFecha;
        } catch (Exception e) {
            // CODE SMELL: Catch block vacío
        }
        return fecha;
    }
}
