<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, com.ecommerce.model.Producto" %>
<!DOCTYPE html>
<html>
<head>
    <title>Productos</title>
</head>
<body>
    <h2>Productos (Factory)</h2>

    <form method="post" action="productos">
        <label>Tipo:</label>
        <select name="tipo">
            <option value="fisico">Físico</option>
            <option value="digital">Digital</option>
        </select>
        <label>Nombre:</label>
        <input type="text" name="nombre" required />
        <label>Precio:</label>
        <input type="number" step="0.01" name="precio" required />
        <button type="submit">Crear</button>
    </form>

    <% String msg = (String) request.getAttribute("msg");
       String error = (String) request.getAttribute("error");
       if (msg != null) { %>
           <p style="color:green;"><%= msg %></p>
       <% } 
       if (error != null) { %>
           <p style="color:red;"><%= error %></p>
       <% } %>

    <h3>Listado</h3>
    <table border="1" cellpadding="5">
        <tr><th>Tipo</th><th>Nombre</th><th>Precio</th></tr>
        <%
            List<Producto> productos = (List<Producto>) request.getAttribute("productos");
            if (productos != null) {
                for (Producto p : productos) {
        %>
        <tr>
            <td><%= p.getTipo() %></td>
            <td><%= p.getNombre() %></td>
            <td>$<%= p.getPrecio() %></td>
        </tr>
        <%   }
           } %>
    </table>

    <p><a href="index.jsp">Volver</a></p>
</body>
</html>

