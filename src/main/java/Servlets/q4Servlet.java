package Servlets;

import Classes.Colaborador;
import Classes.Departamento;
import Classes.Funcao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@WebServlet("/q4")
public class q4Servlet extends HttpServlet {

    private static final String COLABORADORES_ATTR = "colaboradores_q4";
    private static final List<Funcao> FUNCOES = Collections.unmodifiableList(Arrays.asList(
            new Funcao(1, "Programador"),
            new Funcao(2, "Tech Lead"),
            new Funcao(3, "Engenheiro de Software"),
            new Funcao(4, "QA"),
            new Funcao(5, "Product Owner")
    ));
    private static final List<Departamento> DEPARTAMENTOS = Collections.unmodifiableList(Arrays.asList(
            new Departamento(1, "Produto A"),
            new Departamento(2, "Produto B"),
            new Departamento(3, "Sistemas Internos"),
            new Departamento(4, "Clientes Internacionais")
    ));

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String acao = request.getParameter("acao");

        if ("excluir".equals(acao)) {
            excluir(request);
            response.sendRedirect(request.getContextPath() + "/q4");
            return;
        }

        if ("editar".equals(acao)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Colaborador colaborador = buscarPorId(getColaboradores(), id);
            request.setAttribute("colaboradorEdicao", colaborador);
        }

        prepararTela(request);
        request.getRequestDispatcher("/questao4/q4.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nome = request.getParameter("nome");
        String idadeTexto = request.getParameter("idade");
        String funcaoIdTexto = request.getParameter("funcaoId");
        String[] departamentosIds = request.getParameterValues("departamentosIds");
        String idTexto = request.getParameter("id");

        List<String> erros = validar(nome, idadeTexto, funcaoIdTexto, departamentosIds);
        if (!erros.isEmpty()) {
            request.setAttribute("erros", erros);
            request.setAttribute("nomeDigitado", nome);
            request.setAttribute("idadeDigitada", idadeTexto);
            request.setAttribute("funcaoIdDigitada", funcaoIdTexto);
            request.setAttribute("departamentosIdsDigitados", departamentosIds);
            prepararTela(request);
            request.getRequestDispatcher("/questao4/q4.jsp").forward(request, response);
            return;
        }

        int idade = Integer.parseInt(idadeTexto);
        int funcaoId = Integer.parseInt(funcaoIdTexto);
        Funcao funcao = buscarFuncaoPorId(funcaoId);
        List<Departamento> departamentosSelecionados = buscarDepartamentos(departamentosIds);

        List<Colaborador> colaboradores = getColaboradores();
        if (!isNullOrBlank(idTexto)) {
            int id = Integer.parseInt(idTexto);
            Colaborador existente = buscarPorId(colaboradores, id);
            if (existente != null) {
                existente.setNome(nome);
                existente.setIdade(idade);
                existente.setFuncao(funcao);
                existente.setDepartamentos(departamentosSelecionados);
            }
        } else {
            Colaborador novo = new Colaborador(
                    proximoId(colaboradores),
                    nome,
                    idade,
                    departamentosSelecionados,
                    funcao
            );
            colaboradores.add(novo);
        }

        response.sendRedirect(request.getContextPath() + "/q4");
    }

    private void prepararTela(HttpServletRequest request) {
        request.setAttribute("colaboradores", getColaboradores());
        request.setAttribute("funcoes", FUNCOES);
        request.setAttribute("departamentos", DEPARTAMENTOS);
    }

    @SuppressWarnings("unchecked")
    private List<Colaborador> getColaboradores() {
        Object existente = getServletContext().getAttribute(COLABORADORES_ATTR);
        if (existente == null) {
            List<Colaborador> novaLista = Collections.synchronizedList(new ArrayList<>());
            getServletContext().setAttribute(COLABORADORES_ATTR, novaLista);
            return novaLista;
        }
        return (List<Colaborador>) existente;
    }

    private Colaborador buscarPorId(List<Colaborador> colaboradores, int id) {
        for (Colaborador c : colaboradores) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    private Funcao buscarFuncaoPorId(int id) {
        for (Funcao f : FUNCOES) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }

    private List<Departamento> buscarDepartamentos(String[] idsTexto) {
        List<Departamento> selecionados = new ArrayList<>();
        if (idsTexto == null) {
            return selecionados;
        }

        for (String idTexto : idsTexto) {
            int id = Integer.parseInt(idTexto);
            for (Departamento d : DEPARTAMENTOS) {
                if (d.getId() == id) {
                    selecionados.add(d);
                }
            }
        }
        return selecionados;
    }

    private int proximoId(List<Colaborador> colaboradores) {
        int maior = 0;
        for (Colaborador c : colaboradores) {
            if (c.getId() > maior) {
                maior = c.getId();
            }
        }
        return maior + 1;
    }

    private void excluir(HttpServletRequest request) {
        String idTexto = request.getParameter("id");
        if (isNullOrBlank(idTexto)) {
            return;
        }

        int id = Integer.parseInt(idTexto);
        List<Colaborador> colaboradores = getColaboradores();
        colaboradores.removeIf(c -> c.getId() == id);
    }

    private List<String> validar(String nome, String idadeTexto, String funcaoIdTexto, String[] departamentosIds) {
        List<String> erros = new ArrayList<>();

        if (isNullOrBlank(nome)) {
            erros.add("Nome e obrigatorio.");
        }

        if (isNullOrBlank(idadeTexto)) {
            erros.add("Idade e obrigatoria.");
        } else {
            try {
                int idade = Integer.parseInt(idadeTexto);
                if (idade < 18 || idade > 180) {
                    erros.add("Idade nao pode ser menor que 18 nem maior que 180");
                }
            } catch (NumberFormatException e) {
                erros.add("Idade deve ser um numero inteiro.");
            }
        }

        if (isNullOrBlank(funcaoIdTexto)) {
            erros.add("Funcao e obrigatoria.");
        }

        if (departamentosIds == null || departamentosIds.length == 0) {
            erros.add("Selecione ao menos um departamento.");
        }

        return erros;
    }

    private boolean isNullOrBlank(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
