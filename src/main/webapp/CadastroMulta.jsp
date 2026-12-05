<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Multa</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1 style="color:dodgerblue">Multa</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MultaControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idmulta" value="${idmulta}"/>
            
            <p>
                <label style="color:deepskyblue">Valor da Multa:</label>
                <input type="number" step="0.01" name="valor_multa" value="${valor_multa}" size="40" required/>
            </p>
            
            <p>
                <label>Motivo:</label>
                <input type="text" name="motivo" value="${motivo}" size="40" required/>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MultaControlador">
            
            <input type="submit" value="Cancelar" name="btnCancelar"/>
            <input type="hidden" name="opcao" value="cancelar"/>
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <tr>
                <th>Código</th>
                <th>Valor da Multa</th>
                <th>Motivo</th>
                <th colspan="2">Ações</th>
            </tr> 
            
            <c:forEach var="multa" items="${listaMulta}">
                <tr>
                    <td>${multa.idmulta}</td>
                    <td>${multa.valor_multa}</td>
                    <td>${multa.motivo}</td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/MultaControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="idmulta" value="${multa.idmulta}"/>
                            <input type="hidden" name="valor_multa" value="${multa.valor_multa}"/>
                            <input type="hidden" name="motivo" value="${multa.motivo}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/MultaControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="idmulta" value="${multa.idmulta}"/>
                            <input type="hidden" name="valor_multa" value="${multa.valor_multa}"/>
                            <input type="hidden" name="motivo" value="${multa.motivo}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>