package com.mycompany.locarfilmes.controlador;

import com.mycompany.locarfilmes.modelo.entidade.Locacao;
import com.mycompany.locarfilmes.modelo.dao.LocacaoDao;
import com.mycompany.locarfilmes.modelo.dao.ClienteDao;
import com.mycompany.locarfilmes.modelo.dao.FuncionarioDao;
import com.mycompany.locarfilmes.modelo.dao.FormaPagamentoDao;
import com.mycompany.locarfilmes.modelo.entidade.Cliente;
import com.mycompany.locarfilmes.modelo.entidade.FormaPagamento;
import com.mycompany.locarfilmes.modelo.entidade.Funcionario;
import com.mycompany.locarfilmes.servico.WebConstante;
import com.mycompany.locarfilmes.servico.ConverteData;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/LocacaoControlador")
public class LocacaoControlador extends HttpServlet{
    String idaluguel="", data_aluguel="", data_devolucao="", cliente_id="", funcionario_id="", forma_pagamento_id="", opcao="";
    Locacao objLocacao = new Locacao();
    LocacaoDao objLocacaoDao = new LocacaoDao();
    ClienteDao objClienteDao = new ClienteDao();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    FormaPagamentoDao objFormaPagamentoDao = new FormaPagamentoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            idaluguel = request.getParameter("idaluguel");
            data_aluguel = request.getParameter("data_aluguel");
            data_devolucao = request.getParameter("data_devolucao");
            cliente_id = request.getParameter("cliente_id");
            funcionario_id = request.getParameter("funcionario_id");
            forma_pagamento_id = request.getParameter("forma_pagamento_id");
            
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
                    break;
                default:
                    throw new IllegalArgumentException("opcao inválida: "+opcao);
            }
        }catch(NumberFormatException ex){
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos");
        }catch (IllegalArgumentException ex){
            response.getWriter().println("Erro um ou mais parâmetros ausentes");
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objLocacao.setData_aluguel(LocalDate.parse(data_aluguel));
        objLocacao.setData_devolucao(LocalDate.parse(data_devolucao));
        objLocacao.getCliente().setId_cliente(Integer.valueOf(cliente_id));
        objLocacao.getFuncionario().setIdfuncionario(Integer.valueOf(funcionario_id));
        objLocacao.getFormaPagamento().setCod_formapagamento(Integer.valueOf(forma_pagamento_id));
        objLocacaoDao.salvar(objLocacao);
        request.setAttribute("mensagem","Locação cadastrada com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Locacao> listaLocacao = objLocacaoDao.buscarTodosLocacoes();
        request.setAttribute("listaLocacao", listaLocacao);
        
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);

        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);

        List<FormaPagamento> listaFormaPagamento = objFormaPagamentoDao.buscarTodosFormaPagamentos();
        request.setAttribute("listaFormaPagamento", listaFormaPagamento);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroLocacao.jsp");
        dispacher.forward(request, response);
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idaluguel", idaluguel);
        request.setAttribute("data_aluguel", data_aluguel);
        request.setAttribute("data_devolucao", data_devolucao);
        request.setAttribute("cliente_id", cliente_id);
        request.setAttribute("funcionario_id", funcionario_id);
        request.setAttribute("forma_pagamento_id", forma_pagamento_id);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objLocacao.setIdaluguel(Integer.valueOf(idaluguel));
        objLocacao.setData_aluguel(LocalDate.parse(data_aluguel));
        objLocacao.setData_devolucao(LocalDate.parse(data_devolucao));
        objLocacao.getCliente().setId_cliente(Integer.valueOf(cliente_id));
        objLocacao.getFuncionario().setIdfuncionario(Integer.valueOf(funcionario_id));
        objLocacao.getFormaPagamento().setCod_formapagamento(Integer.valueOf(forma_pagamento_id));
        objLocacaoDao.alterar(objLocacao);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idaluguel", idaluguel);
        request.setAttribute("data_aluguel", data_aluguel);
        request.setAttribute("data_devolucao", data_devolucao);
        request.setAttribute("cliente_id", cliente_id);
        request.setAttribute("funcionario_id", funcionario_id);
        request.setAttribute("forma_pagamento_id", forma_pagamento_id);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objLocacao.setIdaluguel(Integer.valueOf(idaluguel));
        objLocacaoDao.excluir(objLocacao);
        request.setAttribute("mensagem", "Locação excluída com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idaluguel", "");
        request.setAttribute("data_aluguel", "");
        request.setAttribute("data_devolucao", "");
        request.setAttribute("cliente_id", "");
        request.setAttribute("funcionario_id", "");
        request.setAttribute("forma_pagamento_id", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}