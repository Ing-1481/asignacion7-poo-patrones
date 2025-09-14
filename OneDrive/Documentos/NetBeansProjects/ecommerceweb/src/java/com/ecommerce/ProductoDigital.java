package com.ecommerce;

public class ProductoDigital extends Producto {
    private String formatoArchivo;
    private double tamanoMB;

    // Constructor nuevo (con id)
    public ProductoDigital(String id, String nombre, double precio, String formatoArchivo, double tamanoMB) {
        super(id, nombre, precio);
        setFormatoArchivo(formatoArchivo);
        setTamanoMB(tamanoMB);
    }

    // Constructor LEGACY (sin id) para no romper Asig. 4
    public ProductoDigital(String nombre, double precio, String formatoArchivo, double tamanoMB) {
        this("PD-" + System.nanoTime(), nombre, precio, formatoArchivo, tamanoMB);
    }

    public String getFormatoArchivo() { return formatoArchivo; }
    public final void setFormatoArchivo(String formatoArchivo) {
        if (formatoArchivo == null || formatoArchivo.trim().isEmpty())
         throw new IllegalArgumentException("Formato de archivo requerido");
        this.formatoArchivo = formatoArchivo.trim();
    }

    public double getTamanoMB() { return tamanoMB; }
    public final void setTamanoMB(double tamanoMB) {
        if (tamanoMB <= 0) throw new IllegalArgumentException("Tamaño debe ser > 0");
        this.tamanoMB = tamanoMB;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Digital " + toString() + " | Formato: " + formatoArchivo + " | " + tamanoMB + "MB");
    }
}
