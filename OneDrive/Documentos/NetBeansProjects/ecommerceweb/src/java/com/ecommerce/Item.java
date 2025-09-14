package com.ecommerce;

public abstract class Item {
    private String id;
    private String nombre;
    private double precio;

    protected Item(String id, String nombre, double precio) {
        setId(id);
        setNombre(nombre);
        setPrecio(precio);
    }

    public String getId() { return id; }
    public final void setId(String id) {
       if (id == null || id.trim().isEmpty())
       this.id = id.trim();
    }

    public String getNombre() { return nombre; }
    public final void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
        this.nombre = nombre.trim();
    }

    public double getPrecio() { return precio; }
    public final void setPrecio(double precio) {
        if (precio < 0) throw new IllegalArgumentException("El precio no puede ser negativo");
        this.precio = precio;
    }

    @Override public String toString() {
        return "[" + id + "] " + nombre + " - S/ " + precio;
    }
}

