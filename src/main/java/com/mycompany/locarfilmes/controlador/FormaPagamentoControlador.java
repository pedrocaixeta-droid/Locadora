package com.mycompany.locarfilmes.controlador;

import com.mycompany.locarfilmes.modelo.dao.FormaPagamentoDao;
import com.mycompany.locarfilmes.modelo.entidade.FormaPagamento;
import com.mycompany.locarfilmes.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/FormaPagamentoControlador")
public class FormaPagamentoControlador extends HttpServlet {

   
    private final FormaPagamentoDao objFormaPagamentoDao = new FormaPagamentoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

           
            request.setAttribute("opcao", opcao);
            request.setAttribute("cod_formapagamento", request.getParameter("cod_formapagamento"));
            request.setAttribute("tipo_pagamento", request.getParameter("tipo_pagamento"));

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }
        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros numéricos não são válidos.");
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: parâmetros inválidos ou ausentes.");
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        FormaPagamento objFormaPagamento = new FormaPagamento();
        objFormaPagamento.setTipo_pagamento(request.getParameter("tipo_pagamento"));
        
        objFormaPagamentoDao.salvar(objFormaPagamento);
        
        request.setAttribute("mensagem", "Forma de pagamento cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        FormaPagamento objFormaPagamento = new FormaPagamento();
        objFormaPagamento.setCod_formapagamento(Integer.valueOf(request.getParameter("cod_formapagamento")));
        objFormaPagamento.setTipo_pagamento(request.getParameter("tipo_pagamento"));
        
        objFormaPagamentoDao.alterar(objFormaPagamento);
        
       
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("cod_formapagamento", "");
        request.setAttribute("tipo_pagamento", "");
        request.setAttribute("mensagem", "Forma de pagamento alterada com sucesso!");
        
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para confirmar a exclusão");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        FormaPagamento objFormaPagamento = new FormaPagamento();
        objFormaPagamento.setCod_formapagamento(Integer.valueOf(request.getParameter("cod_formapagamento")));
        
        objFormaPagamentoDao.excluir(objFormaPagamento);
        
     
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("cod_formapagamento", "");
        request.setAttribute("tipo_pagamento", "");
        request.setAttribute("mensagem", "Forma de pagamento excluída com sucesso!");
        
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("cod_formapagamento", "0");
        request.setAttribute("tipo_pagamento", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<FormaPagamento> listaFormaPagamento = objFormaPagamentoDao.buscarTodosFormaPagamentos();
        request.setAttribute("listaFormaPagamento", listaFormaPagamento);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFormaPagamento.jsp");
        dispatcher.forward(request, response);
    }
}