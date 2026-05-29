<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<body>

<h2>Questao 3 Resultado</h2>
<%
    String tipoResultado = (String) request.getAttribute("tipoResultado");
    if ("erro".equals(tipoResultado)) {
        List<String> erros = (List<String>) request.getAttribute("erros");
%>
    <h3>Erros encontrados:</h3>
    <ul>
        <%
            if (erros != null) {
                for (String erro : erros) {
        %>
            <li><%= erro %></li>
        <%
                }
            }
        %>
    </ul>
<%
    } else if ("lista".equals(tipoResultado)) {
        List<String> listaStrings = (List<String>) request.getAttribute("listaStrings");
%>
    <h3>Lista de Strings</h3>
    <ul>
        <%
            if (listaStrings != null) {
                for (String item : listaStrings) {
        %>
            <li><%= item %></li>
        <%
                }
            }
        %>
    </ul>
<%
    } else if ("tabuada".equals(tipoResultado)) {
        List<String> tabuada = (List<String>) request.getAttribute("tabuada");
%>
    <h3>Tabuadas</h3>
    <pre>
<%
        if (tabuada != null) {
            for (String linha : tabuada) {
                out.println(linha);
            }
        }
%>
    </pre>
<%
    } else {
%>
    <p>Nenhum resultado para exibir.</p>
<%
    }
%>

<a href="index.jsp">Voltar Index</a>
<br>
<a href="questao3/q3.jsp">Voltar Questao 3</a>


</body>
</html>
