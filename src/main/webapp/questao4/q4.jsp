<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ page import="Classes.Colaborador" %>
<%@ page import="Classes.Funcao" %>
<%@ page import="Classes.Departamento" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Set" %>
<%@ page import="java.util.HashSet" %>
<!DOCTYPE html>
<html>
<head>
    <title>Questao 4 - CRUD Colaborador</title>
</head>
<body>
<%
    String ctx = request.getContextPath();
    List<Colaborador> colaboradores = (List<Colaborador>) request.getAttribute("colaboradores");
    List<Funcao> funcoes = (List<Funcao>) request.getAttribute("funcoes");
    List<Departamento> departamentos = (List<Departamento>) request.getAttribute("departamentos");
    Colaborador colaboradorEdicao = (Colaborador) request.getAttribute("colaboradorEdicao");
    List<String> erros = (List<String>) request.getAttribute("erros");

    String nomeDigitado = (String) request.getAttribute("nomeDigitado");
    String idadeDigitada = (String) request.getAttribute("idadeDigitada");
    String funcaoIdDigitada = (String) request.getAttribute("funcaoIdDigitada");
    String[] departamentosIdsDigitados = (String[]) request.getAttribute("departamentosIdsDigitados");

    Set<Integer> departamentosMarcados = new HashSet<>();
    if (colaboradorEdicao != null && colaboradorEdicao.getDepartamentos() != null) {
        for (Departamento d : colaboradorEdicao.getDepartamentos()) {
            departamentosMarcados.add(d.getId());
        }
    } else if (departamentosIdsDigitados != null) {
        for (String idTxt : departamentosIdsDigitados) {
            departamentosMarcados.add(Integer.parseInt(idTxt));
        }
    }

    if (funcoes == null || departamentos == null || colaboradores == null) {
        response.sendRedirect(ctx + "/q4");
        return;
    }
%>

<h2>CRUD de Colaborador</h2>

<% if (erros != null && !erros.isEmpty()) { %>
<h3>Erros:</h3>
<ul>
    <% for (String erro : erros) { %>
    <li><%= erro %></li>
    <% } %>
</ul>
<% } %>

<h3><%= colaboradorEdicao != null ? "Editar Colaborador" : "Novo Colaborador" %></h3>
<form action="<%= ctx %>/q4" method="post">
    <% if (colaboradorEdicao != null) { %>
    <input type="hidden" name="id" value="<%= colaboradorEdicao.getId() %>">
    <% } %>

    Nome:
    <input type="text" name="nome" value="<%= colaboradorEdicao != null ? colaboradorEdicao.getNome() : (nomeDigitado != null ? nomeDigitado : "") %>">
    <br><br>

    Idade:
    <input type="number" name="idade" value="<%= colaboradorEdicao != null ? colaboradorEdicao.getIdade() : (idadeDigitada != null ? idadeDigitada : "") %>">
    <br><br>

    Funcao:
    <select name="funcaoId">
        <option value="">Selecione</option>
        <%
            int funcaoSelecionada = 0;
            if (colaboradorEdicao != null && colaboradorEdicao.getFuncao() != null) {
                funcaoSelecionada = colaboradorEdicao.getFuncao().getId();
            } else if (funcaoIdDigitada != null && !funcaoIdDigitada.trim().isEmpty()) {
                funcaoSelecionada = Integer.parseInt(funcaoIdDigitada);
            }

            if (funcoes != null) {
                for (Funcao f : funcoes) {
        %>
        <option value="<%= f.getId() %>" <%= f.getId() == funcaoSelecionada ? "selected" : "" %>><%= f.getNome() %></option>
        <%
                }
            }
        %>
    </select>
    <br><br>

    Departamentos:
    <br>
    <%
        if (departamentos != null) {
            for (Departamento d : departamentos) {
    %>
    <label>
        <input type="checkbox" name="departamentosIds" value="<%= d.getId() %>" <%= departamentosMarcados.contains(d.getId()) ? "checked" : "" %>>
        <%= d.getNome() %>
    </label>
    <br>
    <%
            }
        }
    %>
    <br>

    <button type="submit"><%= colaboradorEdicao != null ? "Atualizar" : "Cadastrar" %></button>
</form>

<br>
<a href="<%= ctx %>/q4">Limpar Formulario</a>

<h3>Lista de Colaboradores</h3>
<table border="1" cellpadding="6">
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Idade</th>
        <th>Funcao</th>
        <th>Departamentos</th>
        <th>Acoes</th>
    </tr>
    <%
        if (colaboradores != null) {
            for (Colaborador c : colaboradores) {
                StringBuilder dep = new StringBuilder();
                if (c.getDepartamentos() != null) {
                    for (int i = 0; i < c.getDepartamentos().size(); i++) {
                        dep.append(c.getDepartamentos().get(i).getNome());
                        if (i < c.getDepartamentos().size() - 1) {
                            dep.append(", ");
                        }
                    }
                }
    %>
    <tr>
        <td><%= c.getId() %></td>
        <td><%= c.getNome() %></td>
        <td><%= c.getIdade() %></td>
        <td><%= c.getFuncao() != null ? c.getFuncao().getNome() : "" %></td>
        <td><%= dep.toString() %></td>
        <td>
            <a href="<%= ctx %>/q4?acao=editar&id=<%= c.getId() %>">Editar</a>
            |
            <a href="<%= ctx %>/q4?acao=excluir&id=<%= c.getId() %>">Excluir</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

<br>
<a href="<%= ctx %>/index.jsp">Voltar Index</a>
</body>
</html>
