package com.ecommerce;
import java.util.regex.Pattern;

public class Usuario {
    private static final Pattern EMAIL_RE =
        Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private String nombre;
    private String email;

    public Usuario(String nombre, String email) {
        setNombre(nombre);
        setEmail(email);
    }

    public String getNombre() { return nombre; }
    public final void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre requerido");
        this.nombre = nombre.trim();
    }

    public String getEmail() { return email; }
    public final void setEmail(String email) {
        if (email == null || !EMAIL_RE.matcher(email).matches())
            throw new IllegalArgumentException("Email inválido");
        this.email = email.trim();
    }

    public void mostrarInfo() {
        System.out.println("Usuario: " + nombre + " | " + email);
    }
}


