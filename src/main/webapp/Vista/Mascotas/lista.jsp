<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@page import="java.util.List"%>
<%@page import="Modelo.Mascotas"%>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Mascotas</title>
    <link rel="stylesheet" href="/FamilyPetsWeb/Public/css/style_Mascotas.css">
</head>
<body>
 <h2>Lista de Mascotas</h2>
<a class="boton" href="MascotasController?accion=nuevaMascota">Nueva Mascota</a>
<a class="boton" onclick="history.back();">Regresar </a>


<table>
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Edad</th>
        <th>Genero</th>
        
    </tr>
    <%
        List<Mascotas> mascotas = (List<Mascotas>) request.getAttribute("mascotas");
        if (mascotas != null && !mascotas.isEmpty()) {
            for (Mascotas m : mascotas) {
    %>
    <tr>
        <td><%= m.getId() %></td>
        <td><%= m.getNombre() %></td>
        <td><%= m.getEdad() %></td>
        <td><%= m.getGenero() %></td>
    </tr>
    <%
            }
        } else {
    %>
    <tr>
        <td colspan="4">No hay mascotas registradas</td>
    </tr>
    <%
        }
    %>

</table>
</body>
</html>

