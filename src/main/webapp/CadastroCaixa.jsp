<%-- 
    Document   : CadastroCaixa
    Created on : 5 de ago. de 2026, 14:43:40
    Author     : thall
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>CAIXA</title>
        <style>
            form { max-width: 900px !important; }
            /* Estilo ajustado para o tema escuro sem o fundo branco */
            .etapa-header { 
                padding: 5px 0; 
                margin-bottom: 10px; 
                font-weight: bold; 
                color: #fff; 
                border-bottom: 1px solid #444; 
            }
        </style>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>CAIXA N° VENDA: ${idcaixa eq "" ? "0" : idcaixa}</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaControlador">
            <input type="hidden" name="idcaixa" value="${idcaixa}"/>

            
            <div class="etapa-header">ETAPA 1: Dados da Venda</div>
            
            <p>Cliente:
                <select name="cliente_id" ${sessionScope.etapaVenda eq 2 ? 'disabled' : ''} required>
                    <option value="">-- Selecione o Cliente --</option>
                    <c:forEach var="Cliente" items="${listaCliente}">
                        <option value="${Cliente.id_cliente}" ${Cliente.id_cliente eq cliente_id ? 'selected' : ''}>${Cliente.nome}</option>
                    </c:forEach>
                </select>
                <c:if test="${sessionScope.etapaVenda eq 2}">
                    <input type="hidden" name="cliente_id" value="${cliente_id}"/>
                </c:if>
            </p>

            <p>Funcionário:
                <select name="funcionario_id" ${sessionScope.etapaVenda eq 2 ? 'disabled' : ''} required>
                    <option value="">-- Selecione o Funcionário --</option>
                    <c:forEach var="Funcionario" items="${listaFuncionario}">
                        <option value="${Funcionario.idfuncionario}" ${Funcionario.idfuncionario eq funcionario_id ? 'selected' : ''}>${Funcionario.nome}</option>
                    </c:forEach>
                </select>
                <c:if test="${sessionScope.etapaVenda eq 2}">
                    <input type="hidden" name="funcionario_id" value="${funcionario_id}"/>
                </c:if>
            </p>

            <p>Forma de Pagamento:
                <select name="forma_pagamento_id" ${sessionScope.etapaVenda eq 2 ? 'disabled' : ''} required>
                    <option value="">-- Selecione a Forma de Pagamento --</option>
                    <c:forEach var="FormaPagamento" items="${listaFormaPagamento}">
                        <option value="${FormaPagamento.cod_formapagamento}" ${FormaPagamento.cod_formapagamento eq forma_pagamento_id ? 'selected' : ''}>${FormaPagamento.tipo_pagamento}</option>
                    </c:forEach>
                </select>
                <c:if test="${sessionScope.etapaVenda eq 2}">
                    <input type="hidden" name="forma_pagamento_id" value="${forma_pagamento_id}"/>
                </c:if>
            </p>

            <p>Data: 
                <input type="date" name="data_caixa" value="${data_caixa}" ${sessionScope.etapaVenda eq 2 ? 'disabled' : ''} required/>
                <c:if test="${sessionScope.etapaVenda eq 2}">
                    <input type="hidden" name="data_caixa" value="${data_caixa}"/>
                </c:if>
            </p>

            <c:if test="${sessionScope.etapaVenda eq 1}">
                <button type="submit" name="opcao" value="iniciarVenda">Avançar para Itens &raquo;</button>
            </c:if>

            <br/><br/>

          
            <c:if test="${sessionScope.etapaVenda eq 2}">
                <div class="etapa-header">ETAPA 2: Seleção de Filmes</div>
                <table>
                    <tr>
                        <td valign="top">
                            Lista de Produtos:<br/>
                            <select name="filme_id" size="10" style="width: 200px">
                                <c:forEach var="Filme" items="${listaFilme}">
                                    <option value="${Filme.idfilmes}">${Filme.titulo} R$: ${Filme.precoAluguel}</option>
                                </c:forEach>
                            </select>
                        </td>
                        <td align="center" valign="middle" style="padding: 0 15px;">
                            Quant.<br/>
                            <input type="text" name="quant" value="1" size="5"/><br/><br/>
                            <button type="submit" name="opcao" value="adicionarFilme">Adicionar &raquo;</button>
                        </td>
                        <td valign="top">
                            Produtos Vendidos:<br/>
                            <select name="index" size="10" style="width: 300px">
                                <c:forEach var="Item" items="${sessionScope.carrinho}" varStatus="status">
                                    <option value="${status.index}">${Item.filme.titulo} Qde: ${Item.quantidade} R$: ${Item.quantidade * Item.filme.precoAluguel}</option>
                                </c:forEach>
                            </select>
                            <br/>
                            <strong>Total: R$ ${valorTotalCarrinho}</strong>
                        </td>
                        <td valign="bottom" style="padding-left: 10px;">
                            <button type="submit" name="opcao" value="removerFilme">Remover</button>
                        </td>
                    </tr>
                </table>

                <br/>
                <c:choose>
                    <c:when test="${opcao eq 'executarAlterar'}">
                        <button type="submit" name="opcao" value="executarAlterar">Salvar Alteração</button>
                    </c:when>
                    <c:when test="${opcao eq 'executarExcluir'}">
                        <button type="submit" name="opcao" value="executarExcluir">Confirmar Exclusão</button>
                    </c:when>
                    <c:otherwise>
                        <button type="submit" name="opcao" value="cadastrar">Finalizar Venda</button>
                    </c:otherwise>
                </c:choose>
            </c:if>

            <button type="submit" name="opcao" value="cancelar">Cancelar / Nova Venda</button>
        </form>

        <br/>
        <div style="border: 1px solid #444; padding: 5px; width: 600px; height: 30px;">
            ${mensagem}
        </div>

        <hr/>
        <table border="1">
            <c:if test="${not empty listaVenda}">
                <tr><th>Código</th><th>Data</th><th>Cliente</th><th>Funcionário</th><th>Forma Pagto</th><th>Valor</th><th>Ações</th></tr>
            </c:if>
            <c:forEach var="Venda" items="${listaVenda}">
                <tr>
                    <td>${Venda.idaluguel}</td>
                    <td>${Venda.dataAluguelFormatada}</td>
                    <td>${Venda.cliente.nome}</td>
                    <td>${Venda.funcionario.nome}</td>
                    <td>${Venda.formaPagamento.tipo_pagamento}</td>
                    <td>R$ ${Venda.valorTotal}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaControlador" style="display:inline; background:none; border:none; box-shadow:none; padding:0; margin:0;">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="idcaixa" value="${Venda.idaluguel}"/>
                            <input type="hidden" name="data_caixa" value="${Venda.data_aluguel}"/>
                            <input type="hidden" name="cliente_id" value="${Venda.cliente.id_cliente}"/>
                            <input type="hidden" name="funcionario_id" value="${Venda.funcionario.idfuncionario}"/>
                            <input type="hidden" name="forma_pagamento_id" value="${Venda.formaPagamento.cod_formapagamento}"/>
                            <button type="submit">Alterar</button>
                        </form>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaControlador" style="display:inline; background:none; border:none; box-shadow:none; padding:0; margin:0;">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="idcaixa" value="${Venda.idaluguel}"/>
                            <input type="hidden" name="data_caixa" value="${Venda.data_aluguel}"/>
                            <input type="hidden" name="cliente_id" value="${Venda.cliente.id_cliente}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>