package com.biblioteca.services;

import com.biblioteca.models.Usuario;
import java.util.ArrayList;
import java.util.Date;

/**
 * Servicio para gestionar usuarios
 */
public class UsuarioService {
    // CODE SMELL: ArrayList sin generics
    public ArrayList usuarios;
    
    public UsuarioService() {
        usuarios = new ArrayList();
    }
    
    // CODE SMELL: Método con demasiados parámetros
    public boolean registrarUsuario(String nombre, String apellido, String email, 
                                   String telefono, String direccion, int edad, 
                                   String tipoUsuario) {
        // CODE SMELL: Validaciones sin extraer a método
        if (nombre == null || nombre.trim().length() == 0) {
            System.out.println("Error: Nombre inválido");
            return false;
        }
        if (apellido == null || apellido.trim().length() == 0) {
            System.out.println("Error: Apellido inválido");
            return false;
        }
        if (email == null || !email.contains("@")) {
            System.out.println("Error: Email inválido");
            return false;
        }
        
        // Verificar email duplicado
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = (Usuario) usuarios.get(i);
            if (u.email.equals(email)) {
                System.out.println("Error: Email ya registrado");
                return false;
            }
        }
        
        Usuario nuevoUsuario = new Usuario(nombre, apellido, email, telefono, 
                                           direccion, new Date(), edad, tipoUsuario);
        usuarios.add(nuevoUsuario);
        
        System.out.println("Usuario registrado exitosamente");
        return true;
    }
    
    // CODE SMELL: Búsqueda ineficiente
    public Usuario buscarPorEmail(String email) {
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario usuario = (Usuario) usuarios.get(i);
            // CODE SMELL: Comparación case-sensitive
            if (usuario.email.equals(email)) {
                return usuario;
            }
        }
        return null;
    }
    
    // CODE SMELL: Método que retorna null en caso de error
    public Usuario buscarPorNombre(String nombre) {
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario usuario = (Usuario) usuarios.get(i);
            if (usuario.nombre.toLowerCase().contains(nombre.toLowerCase())) {
                return usuario;
            }
        }
        return null;
    }
    
    // CODE SMELL: Método que imprime directamente
    public void listarUsuarios() {
        System.out.println("=== LISTA DE USUARIOS ===");
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = (Usuario) usuarios.get(i);
            System.out.println("Nombre: " + u.getNombreCompleto());
            System.out.println("Email: " + u.email);
            System.out.println("Tipo: " + u.tipoUsuario);
            System.out.println("---");
        }
    }
    
    // CODE SMELL: Método con lógica duplicada
    public boolean eliminarUsuario(String email) {
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario usuario = (Usuario) usuarios.get(i);
            if (usuario.email.equals(email)) {
                usuarios.remove(i);
                System.out.println("Usuario eliminado exitosamente");
                return true;
            }
        }
        System.out.println("Error: Usuario no encontrado");
        return false;
    }
    
    // CODE SMELL: Método con múltiples responsabilidades
    public void actualizarUsuario(String email, String nuevoTelefono, String nuevaDireccion) {
        Usuario usuario = buscarPorEmail(email);
        if (usuario != null) {
            if (nuevoTelefono != null && nuevoTelefono.length() >= 7) {
                usuario.telefono = nuevoTelefono;
            }
            if (nuevaDireccion != null && nuevaDireccion.length() > 0) {
                usuario.direccion = nuevaDireccion;
            }
            System.out.println("Usuario actualizado exitosamente");
        } else {
            System.out.println("Error: Usuario no encontrado");
        }
    }
}
