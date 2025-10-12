<%-- 
    Document   : form
    Created on : 11 oct. 2025, 21:43:47
    Author     : Docente
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.* , com.ep.entity.Producto" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            Producto p = (Producto)request.getAttribute("producto");
            String opcion = (String) request.getAttribute("opcion");
            boolean edit = "update".equals(opcion);
        %>
        <h1><%=edit ? "Editar" : "Nuevo" %></h1>
        <form action="productos" method="post">
            <input type="hidden" name="opcion" value="${modo == 'edit' ? 'update' : 'insert' }">
            <input type="hidden" name="id" value="<%= (p != null) ? p.getIdproducto() : "" %>">
            <input type="text" name="nombre" value="<%= (p != null) ? p.getNombre() : "" %>" required> <br>
            <label>Precio:</label><br>
            <input type="number" step="0.01" name="precio" value="<%= (p != null) ? p.getPrecio() : "" %>""
               required> <br>
            <label>Stock:</label><br>
            <input type="number" name="stock" value="<%= (p != null) ? p.getStock() : "" %>"> <br>
            <button type="submit">Guardar</button>
            <a href="<%= request.getContextPath() %>/productos">Cancelar</a>
        </form>
    </body>
</html>
