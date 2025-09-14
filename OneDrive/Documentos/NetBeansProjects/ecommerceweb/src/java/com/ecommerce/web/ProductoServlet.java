package com.ecommerce.web;

import com.ecommerce.factory.FabricaEntidades;
import com.ecommerce.model.Producto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "ProductoServlet", urlPatterns = {"/productos"})
public class ProductoServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private List<Producto> obtenerListaProductos(HttpServletRequest req) {
        // Guardamos la lista en el contexto de la aplicación (compartida por todos los usuarios)
        List<Producto> lista = (List<Producto>) getServletContext().getAttribute("productos");
        if (lista == null) {
            lista = new ArrayList<>();
            getServletContext().setAttribute("productos", lista);
        }
        return lista;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Producto> productos = obtenerListaProductos(req);
        req.setAttribute("productos", productos);

        // Redirige al JSP correcto
        req.getRequestDispatcher("/productos.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String tipo = req.getParameter("tipo");
        String nombre = req.getParameter("nombre");
        String precioStr = req.getParameter("precio");

        try {
            double precio = Double.parseDouble(precioStr);

            // Usamos la Fábrica para crear el producto
            Producto p = FabricaEntidades.crearProducto(tipo, nombre, precio);

            List<Producto> productos = obtenerListaProductos(req);
            productos.add(p);

            req.setAttribute("productos", productos);
            req.setAttribute("msg", "Producto creado con éxito: " + p.toString());

        } catch (NumberFormatException e) {
            req.setAttribute("error", "Error al crear producto: " + e.getMessage());
        }

        // Volvemos a mostrar la página con el listado actualizado
        req.getRequestDispatcher("/productos.jsp").forward(req, resp);
    }
}

