<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" {content="text/html; charset=UTF-8"}>
        <title>Cadastro de Catálogo</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1 style="color:dodgerblue">Catálogo</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CatalogoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="id_catalogo" value="${id_catalogo}"/>
            
            <p>
                <label style="color:deepskyblue">Nome do Catálogo:</label>
                <input type="text" name="nome_catalogo" value="${nome_catalogo}" size="40" required/>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CatalogoControlador">
            
            <input type="submit" value="Cancelar" name="btnCancelar"/>
            <input type="hidden" name="opcao" value="cancelar"/>
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <tr>
                <th>Código</th>
                <th>Nome do Catálogo</th>
                <th colspan="2">Ações</th>
            </tr> 
            
            <c:forEach var="catalogo" items="${listaCatalogo}">
                <tr>
                    <td>${catalogo.id_catalogo}</td>
                    <td>${catalogo.nome_catalogo}</td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CatalogoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="id_catalogo" value="${catalogo.id_catalogo}"/>
                            <input type="hidden" name="nome_catalogo" value="${catalogo.nome_catalogo}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CatalogoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="id_catalogo" value="${catalogo.id_catalogo}"/>
                            <input type="hidden" name="nome_catalogo" value="${catalogo.nome_catalogo}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>