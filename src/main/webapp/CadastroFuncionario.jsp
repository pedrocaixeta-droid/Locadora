<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Funcionário</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1 style="color:dodgerblue">Funcionário</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idfuncionario" value="${idfuncionario}"/>
            
            <p>
                <label style="color:deepskyblue">Nome:</label>
                <input type="text" name="nome" value="${nome}" size="40" required/>
            </p>
            
            <p>
                <label>Cargo:</label>
                <input type="text" name="cargo" value="${cargo}" size="40" required/>
            </p>
            
            <p>
                <label>Data de Nascimento:</label>
                <input type="date" name="dataNascimento" value="${dataNascimento}" style="width: 295px" required/>
            </p>
            
            <p>
                <label>CPF:</label>
                <input type="text" name="cpf" value="${cpf}" size="40" required/>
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
                <label>Carteira de Trabalho:</label>
                <input type="text" name="carteiraTrabalho" value="${carteiraTrabalho}" size="40" required/>
            </p>

            <p>
                <label>Telefone:</label>
                <input type="text" name="telefone" value="${telefone}" size="40" required/>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            
            <input type="submit" value="Cancelar" name="btnCancelar"/>
            <input type="hidden" name="opcao" value="cancelar"/>
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <tr>
                <th>Código</th>
                <th>Nome</th>
                <th>Cargo</th>
                <th>Data de Nascimento</th>
                <th>CPF</th>
                <th>Email</th>
                <th>Endereço</th>
                <th>Carteira de Trabalho</th>
                <th>Telefone</th>
                <th colspan="2">Ações</th>
            </tr> 
            
            <c:forEach var="funcionario" items="${listaFuncionario}">
                <tr>
                    <td>${funcionario.idfuncionario}</td>
                    <td>${funcionario.nome}</td>
                    <td>${funcionario.cargo}</td>
                    <td>${funcionario.dataNascimento}</td>
                    <td>${funcionario.cpf}</td>
                    <td>${funcionario.email}</td>
                    <td>${funcionario.endereco}</td>
                    <td>${funcionario.carteiraTrabalho}</td>
                    <td>${funcionario.telefone}</td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="idfuncionario" value="${funcionario.idfuncionario}"/>
                            <input type="hidden" name="nome" value="${funcionario.nome}"/>
                            <input type="hidden" name="cargo" value="${funcionario.cargo}"/>
                            <input type="hidden" name="dataNascimento" value="${funcionario.dataNascimento}"/>
                            <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                            <input type="hidden" name="email" value="${funcionario.email}"/>
                            <input type="hidden" name="endereco" value="${funcionario.endereco}"/>
                            <input type="hidden" name="carteiraTrabalho" value="${funcionario.carteiraTrabalho}"/>
                            <input type="hidden" name="telefone" value="${funcionario.telefone}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="idfuncionario" value="${funcionario.idfuncionario}"/>
                            <input type="hidden" name="nome" value="${funcionario.nome}"/>
                            <input type="hidden" name="cargo" value="${funcionario.cargo}"/>
                            <input type="hidden" name="dataNascimento" value="${funcionario.dataNascimento}"/>
                            <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                            <input type="hidden" name="email" value="${funcionario.email}"/>
                            <input type="hidden" name="endereco" value="${funcionario.endereco}"/>
                            <input type="hidden" name="carteiraTrabalho" value="${funcionario.carteiraTrabalho}"/>
                            <input type="hidden" name="telefone" value="${funcionario.telefone}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>