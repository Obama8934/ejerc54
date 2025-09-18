<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Resultado</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/estilos/estilo-resultado.css">

<!-- Librería de confetti -->
<script
	src="https://cdn.jsdelivr.net/npm/canvas-confetti@1.9.3/dist/confetti.browser.min.js"></script>
<!-- Archivo JS propio -->
<script src="${pageContext.request.contextPath}/scripts/confetti.js"></script>
</head>
<body>
	<div class="container">
		<h2>Resultado del intento</h2>

		<%
      // 👉 Recuperar el mensaje que viene desde el Servlet
      // String mensajeSv = ...
      String mensajeSv = request.getParameter("mensaje");
      String intentos = request.getAttribute("intentos");
      // También pensar cómo distinguir si ganó o no
      // (usar equalsIgnoreCase por ejemplo)
       boolean gano = (mensajeSv != null && mensajeSv.equalsIgnoreCase("¡Ganaste!"));

      
    %>

		<!-- 👉 Mostrar el mensaje con su clase correspondiente (ganaste/pista) -->
		<p class="resultado <%-- agregar clase según el caso --%>">
			<%-- imprimir el mensaje recibido del Servlet --%>
		</p>

		<!-- 👉 Mostrar la cantidad de intentos -->
		<p class="intentos">
			Cantidad de intentos:
			<%-- imprimir el atributo de cantidad de intentos --%>
		</p>

		<%
      // 👉 Si ganó, mostrar un link especial que vaya al index.jsp  "Comenzar de nuevo”
 <a href="..." class="ganador">
    <%-- También, si ganó, llamar a la función lanzarConfetti() --%>






		// 👉 Si no, mostrar un link especial "Volver a intentar" que vaya a
		index.jsp <a href="..."> Volver a intentar </a> %>



	</div>
</body>
</html>
