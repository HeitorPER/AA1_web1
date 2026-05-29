package Servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/questao1")
public class Q1Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String p = request.getParameter("alvo");

        if (p == null || p.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/default.jsp");
            return;
        }

        switch (p) {
            case "page1":
                response.sendRedirect(request.getContextPath() + "/questao1/page1.jsp");
                break;

            case "page2":
                response.sendRedirect(request.getContextPath() + "/questao1/page2.jsp");
                break;

            case "page3":
                response.sendRedirect(request.getContextPath() + "/questao1/page3.jsp");
                break;

            default:
                response.sendRedirect(request.getContextPath() + "/questao1/default.jsp");
                break;
        }
    }
}
