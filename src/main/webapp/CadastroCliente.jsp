<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Cliente</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1 style="color:dodgerblue">Cliente</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="id_cliente" value="${id_cliente}"/>
            
            <p>
                <label style="color:deepskyblue">Nome:</label>
                <input type="text" name="nome" value="${nome}" size="40" required/>
            </p>
            
            <p>
                <label>CPF:</label>
                <input type="text" name="cpf" value="${cpf}" size="40" required/>
            </p>
            
            <p>
                <label>Telefone:</label>
                <input type="text" name="telefone" value="${telefone}" size="40" required/>
            </p>
            
            <p>
                <label>Email:</label>
                <input type="email" name="email" value="${email}" size="40" required/>
            </p>

            <p>
                <label>Endereço:</label>
                <input type="text" name="endereco" value="${endereco}" size="40" required/>
            </p>

            <p>
                <label>Data de Nascimento:</label>
                <input type="date" name="DATA_NASCIMENTO" value="${DATA_NASCIMENTO}" style="width: 295px" required/>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
            
            <input type="submit" value="Cancelar" name="btnCancelar"/>
            <input type="hidden" name="opcao" value="cancelar"/>
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <tr>
                <th>Código</th>
                <th>Nome</th>
                <th>CPF</th>
                <th>Telefone</th>
                <th>Email</th>
                <th>Endereço</th>
                <th>Data de Nascimento</th>
                <th colspan="2">Ações</th>
            </tr> 
            
            <c:forEach var="cliente" items="${listaCliente}">
                <tr>
                    <td>${cliente.id_cliente}</td>
                    <td>${cliente.nome}</td>
                    <td>${cliente.cpf}</td>
                    <td>${cliente.telefone}</td>
                    <td>${cliente.email}</td>
                    <td>${cliente.endereco}</td>
                    <td>${cliente.DATA_NASCIMENTO}</td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="id_cliente" value="${cliente.id_cliente}"/>
                            <input type="hidden" name="nome" value="${cliente.nome}"/>
                            <input type="hidden" name="cpf" value="${cliente.cpf}"/>
                            <input type="hidden" name="telefone" value="${cliente.telefone}"/>
                            <input type="hidden" name="email" value="${cliente.email}"/>
                            <input type="hidden" name="endereco" value="${cliente.endereco}"/>
                            <input type="hidden" name="DATA_NASCIMENTO" value="${cliente.DATA_NASCIMENTO}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="id_cliente" value="${cliente.id_cliente}"/>
                            <input type="hidden" name="nome" value="${cliente.nome}"/>
                            <input type="hidden" name="cpf" value="${cliente.cpf}"/>
                            <input type="hidden" name="telefone" value="${cliente.telefone}"/>
                            <input type="hidden" name="email" value="${cliente.email}"/>
                            <input type="hidden" name="endereco" value="${cliente.endereco}"/>
                            <input type="hidden" name="DATA_NASCIMENTO" value="${cliente.DATA_NASCIMENTO}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>