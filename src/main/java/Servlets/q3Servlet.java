package Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/q3calculo")
public class q3Servlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int valor_inicial = Integer.parseInt(request.getParameter("valor_inicial"));
        int valor_final = Integer.parseInt(request.getParameter("valor_final"));

        if (valor_inicial < 0 || valor_final < 0 || valor_inicial > valor_final) {
            List<String> erros = new ArrayList<>();
            List<String> tiposErro = new ArrayList<>();
            if (valor_inicial < 0 || valor_final < 0) {
                tiposErro.add("negativo");
            }
            if (valor_inicial > valor_final) {
                tiposErro.add("inicial > final");
            }
            if (!tiposErro.isEmpty()) {
                erros.add("(" + String.join(", ", tiposErro) + ")");
            }
            request.setAttribute("tipoResultado", "erro");
            request.setAttribute("erros", erros);
        } else if (valor_inicial > 10 || valor_final > 10) {
            int menor = Math.min(valor_inicial, valor_final);
            List<String> listaStrings = new ArrayList<>();
            for (int i = 1; i <= menor; i++) {
                listaStrings.add("String " + i);
            }
            request.setAttribute("tipoResultado", "lista");
            request.setAttribute("listaStrings", listaStrings);
        } else {
            List<String> tabuada = new ArrayList<>();
            for (int numero = valor_inicial; numero <= valor_final; numero++) {
                tabuada.add("Tabuada do " + numero + ":");
                for (int multiplicador = 1; multiplicador <= 10; multiplicador++) {
                    tabuada.add(numero + " x " + multiplicador + " = " + (numero * multiplicador));
                }
                tabuada.add("");
            }
            request.setAttribute("tipoResultado", "tabuada");
            request.setAttribute("tabuada", tabuada);
        }

        request.getRequestDispatcher("/questao3/q3Show.jsp").forward(request, response);

    }
}
