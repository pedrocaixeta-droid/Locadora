<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Forma de Pagamento</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1 style="color:dodgerblue">Forma de Pagamento</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="cod_formapagamento" value="${cod_formapagamento}"/>
            
            <p>
                <label style="color:deepskyblue">Forma de Pagamento:</label>
                <input type="text" name="tipo_pagamento" value="${tipo_pagamento}" size="40" required/>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
            
            <input type="submit" value="Cancelar" name="btnCancelar"/>
            <input type="hidden" name="opcao" value="cancelar"/>
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <c:if test="${not empty listaFormaPagamento}">
            <tr>
                <th>Código</th>
                <th>Forma de Pagamento</th>
                <th colspan="2">Ações</th>
            </tr> 
            </c:if>
            <c:forEach var="formaPagamentoObj" items="${listaFormaPagamento}">
                <tr>
                    <td>${formaPagamentoObj.cod_formapagamento}</td>
                    <td>${formaPagamentoObj.tipo_pagamento}</td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="cod_formapagamento" value="${formaPagamentoObj.cod_formapagamento}"/>
                            <input type="hidden" name="tipo_pagamento" value="${formaPagamentoObj.tipo_pagamento}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="cod_formapagamento" value="${formaPagamentoObj.cod_formapagamento}"/>
                            <input type="hidden" name="tipo_pagamento" value="${formaPagamentoObj.tipo_pagamento}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>