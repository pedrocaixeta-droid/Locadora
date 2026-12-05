<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Filmes</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Filme</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FilmeControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idfilmes" value="${idfilmes}"/>
            
            <p><label>Título:</label> <input type="text" name="titulo" value="${titulo}" size="40" required/></p>
            <p><label>Ano Lançamento:</label> <input type="number" name="anoLancamento" value="${anoLancamento}" size="40" required/></p>
            <p><label>Preço Aluguel:</label> <input type="number" step="0.01" name="precoAluguel" value="${precoAluguel}" size="40" required/></p>
            <p><label>Duração (min):</label> <input type="number" name="duracao" value="${duracao}" size="40" required/></p>
            
            <p><label>Catálogo:</label>
                <select name="catalogo_id">
                    <c:forEach var="Catalogo" items="${listaCatalogo}">
                        <c:choose>
                            <c:when test="${Catalogo.id_catalogo eq catalogo_id}">
                                <option selected value="${Catalogo.id_catalogo}">${Catalogo.nome_catalogo}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Catalogo.id_catalogo}">${Catalogo.nome_catalogo}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <p><label>Gênero:</label>
                <select name="genero_id">
                    <c:forEach var="GeneroFilme" items="${listaGeneroFilme}">
                        <c:choose>
                            <c:when test="${GeneroFilme.idgenero_filme eq genero_id}">
                                <option selected value="${GeneroFilme.idgenero_filme}">${GeneroFilme.nome_genero}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${GeneroFilme.idgenero_filme}">${GeneroFilme.nome_genero}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <p><label>Classificação:</label>
                <select name="classificacao_id">
                    <c:forEach var="Classificacao" items="${listaClassificacao}">
                        <c:choose>
                            <c:when test="${Classificacao.cod_class eq classificacao_id}">
                                <option selected value="${Classificacao.cod_class}">${Classificacao.classificacao}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Classificacao.cod_class}">${Classificacao.classificacao}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FilmeControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>
        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaFilme}">
                <tr><th>Código</th><th>Título</th><th>Ano</th><th>Preço</th><th>Duração</th><th>Catálogo</th><th>Gênero</th><th>Classificação</th><th>Alterar</th><th>Excluir</th></tr>
            </c:if>

            <c:forEach var="Filme" items="${listaFilme}">
                <tr>
                    <td>${Filme.idfilmes}</td>
                    <td>${Filme.titulo}</td>
                    <td>${Filme.anoLancamento}</td>
                    <td>${Filme.precoAluguel}</td>
                    <td>${Filme.duracao}</td>
                    <td>${Filme.catalogo.nome_catalogo}</td>
                    <td>${Filme.generoFilme.nome_genero}</td>
                    <td>${Filme.classificacao.classificacao}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FilmeControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="idfilmes" value="${Filme.idfilmes}"/>
                            <input type="hidden" name="titulo" value="${Filme.titulo}"/>
                            <input type="hidden" name="anoLancamento" value="${Filme.anoLancamento}"/>
                            <input type="hidden" name="precoAluguel" value="${Filme.precoAluguel}"/>
                            <input type="hidden" name="duracao" value="${Filme.duracao}"/>
                            <input type="hidden" name="catalogo_id" value="${Filme.catalogo.id_catalogo}"/>
                            <input type="hidden" name="genero_id" value="${Filme.generoFilme.idgenero_filme}"/>
                            <input type="hidden" name="classificacao_id" value="${Filme.classificacao.cod_class}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FilmeControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="idfilmes" value="${Filme.idfilmes}"/>
                            <input type="hidden" name="titulo" value="${Filme.titulo}"/>
                            <input type="hidden" name="anoLancamento" value="${Filme.anoLancamento}"/>
                            <input type="hidden" name="precoAluguel" value="${Filme.precoAluguel}"/>
                            <input type="hidden" name="duracao" value="${Filme.duracao}"/>
                            <input type="hidden" name="catalogo_id" value="${Filme.catalogo.id_catalogo}"/>
                            <input type="hidden" name="genero_id" value="${Filme.generoFilme.idgenero_filme}"/>
                            <input type="hidden" name="classificacao_id" value="${Filme.classificacao.cod_class}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>