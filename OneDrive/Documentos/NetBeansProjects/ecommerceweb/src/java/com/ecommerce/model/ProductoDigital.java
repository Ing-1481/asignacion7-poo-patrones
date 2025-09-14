package com.ecommerce.model;

public class ProductoDigital extends Producto {
    private final String urlDescarga;

    public ProductoDigital(String nombre, double precio, String urlDescarga) {
        super(nombre, precio);
        this.urlDescarga = urlDescarga;
    }

    @Override
    public String getTipo() { return "DIGITAL"; }

    public String getUrlDescarga() { return urlDescarga; }
}

