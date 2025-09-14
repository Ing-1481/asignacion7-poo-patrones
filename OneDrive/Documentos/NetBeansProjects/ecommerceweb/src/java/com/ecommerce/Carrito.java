package com.ecommerce;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrito {
    private final List<Producto> items = new ArrayList<Producto>();

    public void agregarProducto(Producto p) {
        if (p == null) throw new IllegalArgumentException("Producto nulo");
        items.add(p);
    }

    public void agregarProducto(int id) {
        // Simulación de búsqueda por ID (a futuro: lookup en BD)
        System.out.println("Simulación: agregar producto por ID=" + id);
    }

    public void agregarProducto(String nombre, double precio) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre requerido");
        if (precio < 0) throw new IllegalArgumentException("Precio negativo");

        // Opción A: SI tu ProductoDigital tiene constructor con id (nuevo):
        // items.add(new ProductoDigital("TMP-" + System.nanoTime(), nombre.trim(), precio, "GEN", 1.0));

        // Opción B: SI tu ProductoDigital solo tiene el constructor antiguo (sin id):
        items.add(new ProductoDigital(nombre.trim(), precio, "GEN", 1.0));
    }

    public double getTotal() {
        double total = 0.0;
        for (Producto p : items) {
            total += p.getPrecio();
        }
        return total;
    }

    public List<Producto> getItems() {
        return Collections.unmodifiableList(items);
    }
}


