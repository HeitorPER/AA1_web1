<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<!DOCTYPE html>
<html>
<body>
<h2>Pagina q2</h2>
<form action="../q2criarsessao" method="post">
    Nome: <input type="text" name="nome"><br><br>
    Nível:
    <select name="nivel">
        <option value="alta">alta</option>
        <option value="média">média</option>
        <option value="baixa">baixa</option>
    </select>
    <button type="submit">Cadastrar</button>
</form>

<a href="../q2mostrarsessao">
    Mostrar Sessão
</a>
<br>
<a  href="../q2encerrarsessao">
    Encerrar Sessão
</a>
<br>
<a href="../index.jsp">Voltar Index</a>
</body>
</html>
