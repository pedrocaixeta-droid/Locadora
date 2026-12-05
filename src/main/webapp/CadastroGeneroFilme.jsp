<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Gênero de Filme</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1 style="color:dodgerblue">Gênero de Filme</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/GeneroFilmeControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idgenero_filme" value="${idgenero_filme}"/>
            
            <p>
                <label style="color:deepskyblue">Gênero:</label>
                <input type="text" name="nome_genero" value="${nome_genero}" size="40" required/>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/GeneroFilmeControlador">
            
            <input type="submit" value="Cancelar" name="btnCancelar"/>
            <input type="hidden" name="opcao" value="cancelar"/>
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <tr>
                <th>Código</th>
                <th>Gênero</th>
                <th colspan="2">Ações</th>
            </tr> 
            
            <c:forEach var="generoFilme" items="${listaGeneroFilme}">
                <tr>
                    <td>${generoFilme.idgenero_filme}</td>
                    <td>${generoFilme.nome_genero}</td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/GeneroFilmeControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="idgenero_filme" value="${generoFilme.idgenero_filme}"/>
                            <input type="hidden" name="nome_genero" value="${generoFilme.nome_genero}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/GeneroFilmeControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="idgenero_filme" value="${generoFilme.idgenero_filme}"/>
                            <input type="hidden" name="nome_genero" value="${generoFilme.nome_genero}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>