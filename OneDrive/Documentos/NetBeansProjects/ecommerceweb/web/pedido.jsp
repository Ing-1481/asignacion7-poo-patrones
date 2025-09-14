<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Pedido</title>
</head>
<body>
    <h2>Pedido (Observer)</h2>

    <p>Estado actual: <strong><%= (String) request.getAttribute("estado") %></strong></p>

    <form method="post" action="pedido">
        <label>Nuevo estado:</label>
        <select name="estado">
            <option>CREADO</option>
            <option>PAGADO</option>
            <option>ENVIADO</option>
            <option>ENTREGADO</option>
        </select>
        <button type="submit">Actualizar</button>
    </form>

    <% String msg = (String) request.getAttribute("msg");
       String error = (String) request.getAttribute("error");
       if (msg != null) { %>
           <p style="color:green;"><%= msg %></p>
       <% } 
       if (error != null) { %>
           <p style="color:red;"><%= error %></p>
       <% } %>

    <h3>Notificaciones recibidas</h3>
    <ul>
    <%
      List<String> notifs = (List<String>) session.getAttribute("notificaciones");
      if (notifs != null) {
          for (String n : notifs) {
    %>
          <li><%= n %></li>
    <%
          }
      } else {
    %>
          <li>(Sin notificaciones)</li>
    <%
      }
    %>
    </ul>

    <p><a href="index.jsp">Volver</a></p>
</body>
</html>

