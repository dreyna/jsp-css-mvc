<%-- 
    Document   : prod
    Created on : 11 oct. 2025, 21:13:05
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
        <h1>Productos</h1>
        <hr>
        <p>
            <a href="<%= request.getContextPath()%>/productos?opcion=new">Nuevo Producto</a>
        </p>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Producto</th>
                    <th>Precio</th>
                    <th>Stock</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
        <%
            List<Producto> lista = (List<Producto>)request.getAttribute("datos");
            if(lista !=null)
                for(Producto p: lista){
        %>
        <tr>
            <td><%= p.getIdproducto() %></td>
            <td><%= p.getNombre() %></td>
            <td><%= p.getPrecio() %></td>
            <td><%= p.getStock() %></td>
            <td>
                <a href="<%=request.getContextPath()%>/productos?opcion=edit&id=<%=p.getIdproducto()%>">Editar</a> |
                <a href="productos?opcion=delete&id=<%= p.getIdproducto() %>"
                        onclick="return confirm('¿Eliminar?')">Eliminar</a>
            </td>
        </tr>
        <%}%>
        </tbody>
        </table>
    </body>
</html>
