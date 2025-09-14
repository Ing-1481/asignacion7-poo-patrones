package com.ecommerce.web;

import com.ecommerce.observer.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name="PedidoServlet", urlPatterns={"/pedido"})
public class PedidoServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private List<String> obtenerBandeja(HttpServletRequest req) {
        HttpSession session = req.getSession(true);
        List<String> notifs = (List<String>) session.getAttribute("notificaciones");
        if (notifs == null) {
            notifs = new ArrayList<>();
            session.setAttribute("notificaciones", notifs);
        }
        return notifs;
    }

    private Pedido obtenerPedido(HttpServletRequest req) {
        HttpSession session = req.getSession(true);
        Pedido pedido = (Pedido) session.getAttribute("pedido");
        if (pedido == null) {
            pedido = new Pedido("PED-001");
            // Observadores
            pedido.agregarObservador(new ObservadorInventario());
            pedido.agregarObservador(new ObservadorUI(obtenerBandeja(req)));
            session.setAttribute("pedido", pedido);
        }
        return pedido;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Pedido pedido = obtenerPedido(req);
        req.setAttribute("estado", pedido.getEstado());
        req.getRequestDispatcher("/pedido.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Pedido pedido = obtenerPedido(req);
        String nuevoEstado = req.getParameter("estado");
        if (nuevoEstado != null && !nuevoEstado.trim().isEmpty()) {
            pedido.cambiarEstado(nuevoEstado.trim().toUpperCase());
            req.setAttribute("msg", "Estado actualizado a: " + pedido.getEstado());
        } else {
            req.setAttribute("error", "Estado no válido");
        }
        req.setAttribute("estado", pedido.getEstado());
        req.getRequestDispatcher("/pedido.jsp").forward(req, resp);
    }
}
