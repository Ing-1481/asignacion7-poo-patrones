package com.ecommerce.model;

public abstract class Usuario {
    protected String nombre;
    protected String email;

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }
    public abstract String getRol();

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
}
