<!DOCTYPE html>
<html>
<head>
    <title>Nueva Mascota</title>
    <link rel="stylesheet" href="/FamilyPetsWeb/Public/css/style_nueva_mascota.css">
</head>
<body>
    <div class="form-container">
        <h2>Registrar Nueva Mascota</h2>
        <form action="MascotasController?accion=guardarMascota" method="post">
            <label>Nombre:</label><input type="text" name="nombre" required>
            <label>Edad:</label><input type="number" name="edad" required>
            <label>Genero:</label><input type="text" name="genero" required>
            <input type="submit" class="boton" value="Guardar">
            <button type="button" class="boton" onclick="history.back();">Regresar</button>
        </form>
    </div>
</body>
</html>
