<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Classificação</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1 style="color:dodgerblue">Classificação</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClassificacaoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="cod_class" value="${cod_class}"/>
            
            <p>
                <label style="color:deepskyblue">Classificação:</label>
                <input type="text" name="classificacao" value="${classificacao}" size="40" required/>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClassificacaoControlador">
            
            <input type="submit" value="Cancelar" name="btnCancelar"/>
            <input type="hidden" name="opcao" value="cancelar"/>
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <tr>
                <th>Código</th>
                <th>Classificação</th>
                <th colspan="2">Ações</th>
            </tr> 
            
            <c:forEach var="classificacaoObj" items="${listaClassificacao}">
                <tr>
                    <td>${classificacaoObj.cod_class}</td>
                    <td>${classificacaoObj.classificacao}</td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClassificacaoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="cod_class" value="${classificacaoObj.cod_class}"/>
                            <input type="hidden" name="classificacao" value="${classificacaoObj.classificacao}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClassificacaoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="cod_class" value="${classificacaoObj.cod_class}"/>
                            <input type="hidden" name="classificacao" value="${classificacaoObj.classificacao}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>