package com.biblioteca.utils;

/**
 * Utilidad para validaciones - Contiene code smells
 */
public class ValidadorUtil {
    
    // CODE SMELL: Método con lógica compleja sin comentarios
    public static boolean validarEmail(String email) {
        if (email == null) return false;
        if (email.length() == 0) return false;
        if (!email.contains("@")) return false;
        if (email.indexOf("@") == 0) return false;
        if (email.indexOf("@") == email.length() - 1) return false;
        
        String[] partes = email.split("@");
        if (partes.length != 2) return false;
        if (partes[1].length() == 0) return false;
        if (!partes[1].contains(".")) return false;
        
        return true;
    }
    
    // CODE SMELL: Método con demasiados parámetros booleanos
    public static boolean validarTexto(String texto, boolean permitirVacio, 
                                      boolean permitirEspacios, boolean permitirNumeros,
                                      boolean permitirCaracteresEspeciales, 
                                      int longitudMinima, int longitudMaxima) {
        if (texto == null) return false;
        
        if (!permitirVacio && texto.length() == 0) return false;
        
        if (texto.length() < longitudMinima) return false;
        if (texto.length() > longitudMaxima) return false;
        
        if (!permitirEspacios && texto.contains(" ")) return false;
        
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isDigit(c) && !permitirNumeros) return false;
            if (!Character.isLetterOrDigit(c) && c != ' ' && !permitirCaracteresEspeciales) 
                return false;
        }
        
        return true;
    }
    
    // CODE SMELL: Magic numbers
    public static boolean validarTelefono(String telefono) {
        if (telefono == null) return false;
        if (telefono.length() < 7) return false;
        if (telefono.length() > 15) return false;
        
        for (int i = 0; i < telefono.length(); i++) {
            char c = telefono.charAt(i);
            if (!Character.isDigit(c) && c != '-' && c != '+' && c != ' ') {
                return false;
            }
        }
        return true;
    }
    
    // CODE SMELL: Método que retorna int para representar estados booleanos
    public static int validarEdad(int edad) {
        if (edad < 0) return -1;
        if (edad > 120) return -2;
        if (edad < 18) return 0;
        return 1;
    }
    
    // CODE SMELL: Método sin uso y con lógica innecesariamente compleja
    public static boolean validarISBN(String isbn) {
        if (isbn == null) return false;
        
        String isbnLimpio = "";
        for (int i = 0; i < isbn.length(); i++) {
            char c = isbn.charAt(i);
            if (c != '-' && c != ' ') {
                isbnLimpio += c;
            }
        }
        
        if (isbnLimpio.length() != 10 && isbnLimpio.length() != 13) {
            return false;
        }
        
        return true;
    }
}
