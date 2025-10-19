<%-- 
    Document   : nuevo
    Created on : 18/10/2025, 12:36:07 p. m.
    Author     : raul_
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Nueva Fundación</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/Public/css/style_nueva_mascota.css">
</head>
<body>
<div class="form-container">
    <h2>Registrar Nueva Fundación</h2>
    <form action="FundacionController?accion=guardarFundacion" method="post">
        <label>Nombre:</label>
        <input type="text" name="nombre" required>
        
        <label>Dirección:</label>
        <input type="text" name="direccion" required>
        
        <label>RUT:</label>
        <input type="text" name="rut" required>
        
        <input type="submit" class="boton" value="Guardar">
        <button type="button" class="boton" onclick="history.back();">Regresar</button>
    </form>
</div>
</body>
</html>
