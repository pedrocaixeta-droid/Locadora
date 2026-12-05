<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Locações</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Locação</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/LocacaoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idaluguel" value="${idaluguel}"/>
            
            <p><label>Data de Aluguel:</label> <input type="date" name="data_aluguel" value="${data_aluguel}" size="40" required/></p>
            <p><label>Data de Devolução:</label> <input type="date" name="data_devolucao" value="${data_devolucao}" size="40" required/></p>
            
            <p><label>Cliente:</label>
                <select name="cliente_id">
                    <c:forEach var="Cliente" items="${listaCliente}">
                        <c:choose>
                            <c:when test="${Cliente.id_cliente eq cliente_id}">
                                <option selected value="${Cliente.id_cliente}">${Cliente.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Cliente.id_cliente}">${Cliente.nome}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <p><label>Funcionário:</label>
                <select name="funcionario_id">
                    <c:forEach var="Funcionario" items="${listaFuncionario}">
                        <c:choose>
                            <c:when test="${Funcionario.idfuncionario eq funcionario_id}">
                                <option selected value="${Funcionario.idfuncionario}">${Funcionario.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Funcionario.idfuncionario}">${Funcionario.nome}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <p><label>Forma de Pagamento:</label>
                <select name="forma_pagamento_id">
                    <c:forEach var="FormaPagamento" items="${listaFormaPagamento}">
                        <c:choose>
                            <c:when test="${FormaPagamento.cod_formapagamento eq forma_pagamento_id}">
                                <option selected value="${FormaPagamento.cod_formapagamento}">${FormaPagamento.tipo_pagamento}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${FormaPagamento.cod_formapagamento}">${FormaPagamento.tipo_pagamento}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/LocacaoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>
        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaLocacao}">
                <tr><th>Código</th><th>Data Aluguel</th><th>Data Devolução</th><th>Cliente</th><th>Funcionário</th><th>Forma Pagamento</th><th>Alterar</th><th>Excluir</th></tr>
            </c:if>

            <c:forEach var="Locacao" items="${listaLocacao}">
                <tr>
                    <td>${Locacao.idaluguel}</td>
                    <td>${Locacao.dataAluguelFormatada}</td>
                    <td>${Locacao.dataDevolucaoFormatada}</td>
                    <td>${Locacao.cliente.nome}</td>
                    <td>${Locacao.funcionario.nome}</td>
                    <td>${Locacao.formaPagamento.tipo_pagamento}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/LocacaoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="idaluguel" value="${Locacao.idaluguel}"/>
                            <input type="hidden" name="data_aluguel" value="${Locacao.data_aluguel}"/>
                            <input type="hidden" name="data_devolucao" value="${Locacao.data_devolucao}"/>
                            <input type="hidden" name="cliente_id" value="${Locacao.cliente.id_cliente}"/>
                            <input type="hidden" name="funcionario_id" value="${Locacao.funcionario.idfuncionario}"/>
                            <input type="hidden" name="forma_pagamento_id" value="${Locacao.formaPagamento.cod_formapagamento}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/LocacaoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="idaluguel" value="${Locacao.idaluguel}"/>
                            <input type="hidden" name="data_aluguel" value="${Locacao.data_aluguel}"/>
                            <input type="hidden" name="data_devolucao" value="${Locacao.data_devolucao}"/>
                            <input type="hidden" name="cliente_id" value="${Locacao.cliente.id_cliente}"/>
                            <input type="hidden" name="funcionario_id" value="${Locacao.funcionario.idfuncionario}"/>
                            <input type="hidden" name="forma_pagamento_id" value="${Locacao.formaPagamento.cod_formapagamento}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>