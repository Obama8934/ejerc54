<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Juego del Número Secreto</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/estilos/estilo-index.css">
</head>
<body>
  <div class="container">
    <h1>🎯 Adivina el número secreto</h1>

    <form action="${pageContext.request.contextPath}/JuegoServlet" method="post">
      <label>Ingresa un número (1-100):</label>
      <input type="number" name="intento" required min="1" max="100">
      <button type="submit">Probar</button>
    </form>

  </div>
</body>

</html>


