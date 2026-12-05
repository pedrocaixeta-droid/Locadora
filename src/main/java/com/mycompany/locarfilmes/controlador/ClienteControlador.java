package com.mycompany.locarfilmes.controlador;



import com.mycompany.locarfilmes.modelo.dao.ClienteDao;
import com.mycompany.locarfilmes.modelo.entidade.Cliente;

import com.mycompany.locarfilmes.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/ClienteControlador")
public class ClienteControlador extends HttpServlet{
    String id_cliente="", nome="", opcao="", cpf="", telefone="", email="", endereco="", DATA_NASCIMENTO="";
    Cliente objCliente = new Cliente();
    ClienteDao objClienteDao = new ClienteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            id_cliente = request.getParameter("id_cliente");
            nome = request.getParameter("nome");
            cpf = request.getParameter("cpf");
            telefone = request.getParameter("telefone");
            email = request.getParameter("email");
            endereco = request.getParameter("endereco");
            DATA_NASCIMENTO = request.getParameter("DATA_NASCIMENTO");
            
            switch(opcao){
                case "cadastrar": 
                    cadastrar(request,response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request,response);
                    break;
                case "executarAlterar":
                    executarAlterar(request,response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request,response);
                    break;
                case "executarExcluir":
                    executarExcluir(request,response);
                    break;
                case "cancelar":
                    cancelar(request,response);
                default:
                    throw new IllegalArgumentException("opcao inválida: "+opcao);
            }
        }catch(NumberFormatException ex){
            response.getWriter().println("Erro: um ou mais parêmetrso não são válidos");
        }catch (IllegalArgumentException ex){
            response.getWriter().println("Erro um ou mais parâmetros ausentes");
        }
    }
    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setNome(nome);
        objCliente.setCpf(cpf);
        objCliente.setTelefone(telefone);
        objCliente.setEmail(email);
        objCliente.setEndereco(endereco);
        objCliente.setDATA_NASCIMENTO(Date.valueOf(DATA_NASCIMENTO));
        objClienteDao.salvar(objCliente);
         request.setAttribute("mensagem","Cliente cadastrado com sucesso");
         encaminharPagina(request, response);
    }
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("id_cliente", id_cliente);
        request.setAttribute("nome", nome);
        request.setAttribute("cpf", cpf);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("endereco", endereco);
        request.setAttribute("DATA_NASCIMENTO", DATA_NASCIMENTO);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCliente.setId_cliente(Integer.valueOf(id_cliente));
        objCliente.setNome(nome);
        objCliente.setCpf(cpf);
        objCliente.setTelefone(telefone);
        objCliente.setEmail(email);
        objCliente.setEndereco(endereco);
        objCliente.setDATA_NASCIMENTO(Date.valueOf(DATA_NASCIMENTO));
        objClienteDao.alterar(objCliente);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("id_cliente", id_cliente);
        request.setAttribute("nome", nome);
        request.setAttribute("cpf", cpf);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("endereco", endereco);
        request.setAttribute("DATA_NASCIMENTO", DATA_NASCIMENTO);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCliente.setId_cliente(Integer.valueOf(id_cliente));
        objClienteDao.excluir(objCliente);
        request.setAttribute("mensagem", "Cliente excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("id_cliente", "0");
        request.setAttribute("nome", "");
        request.setAttribute("cpf", "");
        request.setAttribute("telefone", "");
        request.setAttribute("email", "");
        request.setAttribute("endereco", "");
        request.setAttribute("DATA_NASCIMENTO", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}