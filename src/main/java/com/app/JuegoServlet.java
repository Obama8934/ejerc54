package com.app;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.Random;

@WebServlet("/JuegoServlet")
public class JuegoServlet extends HttpServlet {

    // 👉 Variables de estado del juego:
    // - numeroSecreto: almacena el número que deben adivinar
    // - cantIntentos: cuenta la cantidad de veces que el jugador intentó
    private int numeroSecreto;
    private int cantIntentos;

      //  Agregar un método privado reiniciarJuego() que genere un nuevo número secreto
      // y resetee la cantidad de intentos cuando alguien gana.
    private void reiniciarJuego() {
    	numeroSecreto = new Random().nextInt(100) + 1; // número entre 1 y 100
        cantIntentos = 0;
        System.out.println("Nuevo número secreto generado: " + numeroSecreto);
    }

    @Override
    public void init() throws ServletException {
        super.init();
        // 👉 Al iniciar el servlet, inicializar el número secreto y los intentos
       // Darle un valor a la variable cantIntentos. Cuál debe ser al inicio?
        numeroSecreto = new Random().nextInt(100) + 1; // genera número entre 1 y 100
        cantIntentos = 0;
        // Mostrar por consola con SYSO el número generado.
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 👉 Acá deben implementar la lógica principal del juego:

        // 1. Capturar el número ingresado desde el formulario (request.getParameter).
        //    Recordar que lo reciben como String.
    	String intento = request.getParameter("intento");

        // 2. Validar que no sea nulo ni vacío (variable!= null && !variable.isBlank() )
    	if (intento!= null && !intento.isBlank()) {
    		 System.err.println("ingrese algo mas aceptable");
		}
    	else {
    		cantIntentos++;
    		request.setAttribute("intentos", cantIntentos);
    	}
        //    Si es válido, aumentar la cantidad de intentos y guardarlo como atributo (recordar:
       // setAttribute guarda el atributo para luego ser enviado

        // 3. Convertir el String a número entero. 
//Ejemplo: int variableInt = Integer.parseInt(variable).
    	int intentoInt = Integer.parseInt(intento);

        // 4. Comparar el número ingresado con el numeroSecreto:
        //    - Si son iguales → mensaje de GANADOR 🎉, y reiniciar el juego con el metodo
       // reiniciarJuego()
        //    - Si es menor → mensaje: "El número secreto es mayor"
        //    - Si es mayor → mensaje: "El número secreto es menor"
    	String mensaje = "";

    	if (intentoInt == numeroSecreto) {
    	    mensaje = " GANADOR 🎉";
    	    reiniciarJuego(); 
    	} else if (intentoInt < numeroSecreto) {
    	    mensaje = "El número secreto es mayor";
    	} else {
    	    mensaje = "El número secreto es menor";
    	}
        // 5. Guardar ese mensaje como atributo para enviarlo al JSP
        // usando setAttribute 
    	request.setAttribute("mensaje", mensaje);

        // 6. Redirigir al JSP resultado.jsp usando RequestDispatcher.
        RequestDispatcher rd = request.getRequestDispatcher("vistas/resultado.jsp");
        rd.forward(request, response);

  
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }
}


