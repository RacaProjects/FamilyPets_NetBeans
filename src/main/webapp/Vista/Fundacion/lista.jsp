<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="Modelo.Fundacion" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Fundaciones</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/Public/css/style_Mascotas.css">
</head>
<body>
<h2>Lista de Fundaciones</h2>
<a href="FundacionController?accion=nuevaFundacion" class="boton">Nueva Fundación</a>
<a class="boton" onclick="history.back();">Regresar </a>
<table>
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Dirección</th>
        <th>RUT</th>
    </tr>
    <%
        List<Fundacion> fundaciones = (List<Fundacion>) request.getAttribute("fundaciones");
        if (fundaciones != null && !fundaciones.isEmpty()) {
            for (Fundacion f : fundaciones) {
    %>
    <tr>
        <td><%= f.getIdFundacion() %></td>
        <td><%= f.getNombre() %></td>
        <td><%= f.getDireccion() %></td>
        <td><%= f.getRut() %></td>
    </tr>
    <%
            }
        } else {
    %>
    <tr>
        <td colspan="4">No hay fundaciones registradas.</td>
    </tr>
    <%
        }
    %>
</table>
</body>
</html>



