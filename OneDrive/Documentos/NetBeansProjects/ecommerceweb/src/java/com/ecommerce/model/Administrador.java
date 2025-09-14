package com.ecommerce.model;

public class Administrador extends Usuario {
    public Administrador(String nombre, String email) {
        super(nombre, email);
    }
    @Override
    public String getRol() { return "ADMIN"; }
}

