package com.ecommerce.factory;

import com.ecommerce.model.*;

public class FabricaEntidades {

    public static Producto crearProducto(String tipo, String nombre, double precio) {
        String t = tipo == null ? "" : tipo.trim().toLowerCase();
        switch (t) {
            case "fisico":
                return new ProductoFisico(nombre, precio, 10); // stock por defecto
            case "digital":
                return new ProductoDigital(nombre, precio, "http://descargas.com/" + nombre.replace(" ", "_"));
            default:
                throw new IllegalArgumentException("Tipo de producto no soportado: " + tipo);
        }
    }

    public static Usuario crearUsuario(String tipo, String nombre, String email) {
        String t = tipo == null ? "" : tipo.trim().toLowerCase();
        switch (t) {
            case "cliente":
                return new Cliente(nombre, email);
            case "admin":
                return new Administrador(nombre, email);
            default:
                throw new IllegalArgumentException("Tipo de usuario no soportado: " + tipo);
        }
    }
}
