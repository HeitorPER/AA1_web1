package Servlets;

import Classes.Pessoa;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/q2criarsessao")
public class q2criarsessao extends HttpServlet{

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {

            String nome = request.getParameter("nome");
            String nivel = request.getParameter("nivel");

            Pessoa p = new Pessoa(nome, nivel);

            HttpSession session = request.getSession();
            session.setAttribute("pessoa", p);

            response.sendRedirect(request.getContextPath() + "/questao2/q2.jsp");
        }
    }
