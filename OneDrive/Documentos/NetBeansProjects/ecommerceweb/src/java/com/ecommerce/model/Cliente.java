package com.ecommerce.model;

public class Cliente extends Usuario {
    public Cliente(String nombre, String email) {
        super(nombre, email);
    }
    @Override
    public String getRol() { return "CLIENTE"; }
}

