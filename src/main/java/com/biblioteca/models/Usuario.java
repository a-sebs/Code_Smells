package com.biblioteca.models;

import java.util.Date;

/**
 * Clase Usuario - Contiene code smells para análisis
 */
public class Usuario {
    // CODE SMELL: Campos públicos
    public String nombre;
    public String apellido;
    public String email;
    public String telefono;
    public String direccion;
    public Date fechaRegistro;
    public int edad;
    public String tipoUsuario; // "ESTUDIANTE", "PROFESOR", "EXTERNO"
    
    // CODE SMELL: Constructor sin validaciones
    public Usuario(String nombre, String apellido, String email, String telefono, 
                   String direccion, Date fechaRegistro, int edad, String tipoUsuario) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.fechaRegistro = fechaRegistro;
        this.edad = edad;
        this.tipoUsuario = tipoUsuario;
    }
    
    // CODE SMELL: Concatenación de strings en loop
    public String getNombreCompleto() {
        String resultado = "";
        resultado = resultado + nombre;
        resultado = resultado + " ";
        resultado = resultado + apellido;
        return resultado;
    }
    
    // CODE SMELL: Lógica duplicada y magic numbers
    public int getMaximoPrestamos() {
        if (tipoUsuario == "ESTUDIANTE") {
            return 3;
        } else if (tipoUsuario == "PROFESOR") {
            return 10;
        } else if (tipoUsuario == "EXTERNO") {
            return 2;
        }
        return 1;
    }
    
    // CODE SMELL: Método largo con múltiples responsabilidades
    public String validarDatos() {
        String errores = "";
        if (nombre == null || nombre.length() == 0) {
            errores += "Nombre vacío. ";
        }
        if (apellido == null || apellido.length() == 0) {
            errores += "Apellido vacío. ";
        }
        if (email == null || email.length() == 0) {
            errores += "Email vacío. ";
        }
        if (email != null && !email.contains("@")) {
            errores += "Email inválido. ";
        }
        if (edad < 0 || edad > 120) {
            errores += "Edad inválida. ";
        }
        if (telefono == null || telefono.length() < 7) {
            errores += "Teléfono inválido. ";
        }
        return errores;
    }
    
    // CODE SMELL: Método que no se usa
    public void metodoSinUso() {
        System.out.println("Este método nunca se llama");
    }
}
