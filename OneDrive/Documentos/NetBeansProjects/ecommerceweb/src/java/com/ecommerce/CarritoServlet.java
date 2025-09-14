package com.ecommerce;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;   // <— importante
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "CarritoServlet", urlPatterns = {"/carrito"})
public class CarritoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // === PRUEBA Asignación 5 (encapsulamiento + abstracción) ===
        // Usa los constructores con id. Si aún no los añadiste, usa los "legacy" sin id.
        Producto p1 = new ProductoDigital("PD-001", "Ebook Java", 15.0, "PDF", 5.0);
        Producto p2 = new ProductoFisico("PF-001", "Camiseta", 25.0, 0.5, "M");

        Carrito carrito = new Carrito();
        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);

        // Polimorfismo + override (se verá en el log del servidor)
        p1.mostrarDetalle();
        p2.mostrarDetalle();

        // Evidencia visible en el navegador
        out.println("<h3>=== Prueba Carrito (Asignación 5) ===</h3>");
        out.println("Items en carrito: " + carrito.getItems().size() + "<br>");
        out.println("Total: " + carrito.getTotal() + "<br>");

        // Validación de dominio (opcional)
        try {
            ProductoFisico productoFisico = new ProductoFisico("PF-ERR", "X", -10, 0.5, "M"); // debe fallar (precio negativo)
        } catch (IllegalArgumentException ex) {
            out.println("Validación OK (precio negativo rechazado): " + ex.getMessage());
        }
    }
}
