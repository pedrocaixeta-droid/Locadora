<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilo.css"/>

<nav>
    <ul>
        <li class="marca-locadora" aria-label="LocarFilmes">
           
            <span>LOCARFILMES</span>
        </li>
        <li><a href="${pageContext.request.contextPath}/index.jsp">HOME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTE</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CatalogoControlador?opcao=cancelar">CATALOGO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClassificacaoControlador?opcao=cancelar">CLASSIFICACAO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador?opcao=cancelar">FORMA DE PAGAMENTO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">FUNCIONARIO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/GeneroFilmeControlador?opcao=cancelar">GENERO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/MultaControlador?opcao=cancelar">MULTA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FilmeControlador?opcao=cancelar">FILME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/LocacaoControlador?opcao=cancelar">LOCACAO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CaixaControlador?opcao=cancelar">CAIXA</a></li>
        <c:if test="${empty sessionScope.usuarioLogado}">
            <li><a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a></li>
        </c:if>
        <c:if test="${not empty sessionScope.usuarioLogado}">
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">LOGOUT (<c:out value="${sessionScope.usuarioLogado.nomeUsuario}"/>)</a></li>
        </c:if>
    </ul>
</nav>