package com.ecommerce;

public class ProductoFisico extends Producto {
    private double pesoKg;
    private String dimensiones;

    // Constructor nuevo (con id)
    public ProductoFisico(String id, String nombre, double precio, double pesoKg, String dimensiones) {
        super(id, nombre, precio);
        setPesoKg(pesoKg);
        setDimensiones(dimensiones);
    }

    // Constructor LEGACY (sin id) para no romper Asig. 4
    public ProductoFisico(String nombre, double precio, double pesoKg, String dimensiones) {
        this("PF-" + System.nanoTime(), nombre, precio, pesoKg, dimensiones);
    }

    public double getPesoKg() { return pesoKg; }
    public final void setPesoKg(double pesoKg) {
        if (pesoKg <= 0) throw new IllegalArgumentException("Peso debe ser > 0");
        this.pesoKg = pesoKg;
    }

    public String getDimensiones() { return dimensiones; }
    public final void setDimensiones(String dimensiones) {
        if (dimensiones == null || dimensiones.trim().isEmpty())
        throw new IllegalArgumentException("Dimensiones requeridas");
        this.dimensiones = dimensiones.trim();
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Físico " + toString() + " | Peso: " + pesoKg + "kg | Dimensiones: " + dimensiones);
    }
}


