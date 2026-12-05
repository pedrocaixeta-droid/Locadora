package com.mycompany.locarfilmes.controlador;

import com.mycompany.locarfilmes.modelo.entidade.Caixa;
import com.mycompany.locarfilmes.modelo.dao.CaixaDao;
import com.mycompany.locarfilmes.modelo.dao.ClienteDao;
import com.mycompany.locarfilmes.modelo.dao.FilmeDao;
import com.mycompany.locarfilmes.modelo.dao.FormaPagamentoDao;
import com.mycompany.locarfilmes.modelo.dao.FuncionarioDao;
import com.mycompany.locarfilmes.modelo.dao.LocacaoDao;
import com.mycompany.locarfilmes.modelo.entidade.Filme;
import com.mycompany.locarfilmes.modelo.entidade.Locacao;
import com.mycompany.locarfilmes.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/CaixaControlador")
public class CaixaControlador extends HttpServlet {
    String idcaixa = "", data_caixa = "", cliente_id = "", opcao = "", filme_id = "", index = "", quant = "", funcionario_id = "", forma_pagamento_id = "";
    
    LocacaoDao objVendaDao = new LocacaoDao();
    ClienteDao objClienteDao = new ClienteDao();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    FormaPagamentoDao objFormaPagamentoDao = new FormaPagamentoDao();
    FilmeDao objFilmeDao = new FilmeDao();
    CaixaDao objCaixaDao = new CaixaDao();

    private boolean estaEditando() {
        return idcaixa != null && !idcaixa.isEmpty() && !idcaixa.equals("0");
    }

    private double calcularTotalCarrinho(List<Caixa> carrinho) {
        double total = 0;
        if (carrinho != null) {
            for (Caixa item : carrinho) {
                if (item.getFilme() != null && item.getFilme().getPrecoAluguel() != null && item.getQuantidade() != null) {
                    total += item.getFilme().getPrecoAluguel() * item.getQuantidade();
                }
            }
        }
        return total;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idcaixa = request.getParameter("idcaixa");
            data_caixa = request.getParameter("data_caixa");
            cliente_id = request.getParameter("cliente_id");
            filme_id = request.getParameter("filme_id");
            index = request.getParameter("index");
            quant = request.getParameter("quant");
            funcionario_id = request.getParameter("funcionario_id");
            forma_pagamento_id = request.getParameter("forma_pagamento_id");

            if (idcaixa == null) idcaixa = "";
            if (cliente_id == null) cliente_id = "";
            if (data_caixa == null) data_caixa = "";
            if (quant == null || quant.isEmpty()) quant = "1";

            switch (opcao) {
                case "iniciarVenda":
                    iniciarVenda(request, response);
                    break;
                case "cadastrar":
                    finalizarVenda(request, response);
                    break;
                case "adicionarFilme":
                    adicionarFilme(request, response);
                    break;
                case "removerFilme":
                    removerFilme(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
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
                default:
                    encaminharPagina(request, response);
            }
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro: " + ex.getMessage());
            encaminharPagina(request, response);
        }
    }

    protected void iniciarVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        // Valida se todos os dados obrigatórios da etapa 1 foram fornecidos
        if (cliente_id.isEmpty() || funcionario_id.isEmpty() || forma_pagamento_id.isEmpty() || data_caixa.isEmpty()) {
            request.setAttribute("mensagem", "Preencha todos os dados iniciais antes de continuar!");
            session.setAttribute("etapaVenda", 1);
        } else {
            // Guarda dados temporários na sessão
            session.setAttribute("cliente_id_sessao", cliente_id);
            session.setAttribute("funcionario_id_sessao", funcionario_id);
            session.setAttribute("forma_pagamento_id_sessao", forma_pagamento_id);
            session.setAttribute("data_caixa_sessao", data_caixa);
            session.setAttribute("etapaVenda", 2);
            request.setAttribute("mensagem", "Dados confirmados. Agora adicione os itens ao carrinho.");
        }
        encaminharPagina(request, response);
    }

    protected void finalizarVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<Caixa> carrinho = (List<Caixa>) session.getAttribute("carrinho");

        if (carrinho == null || carrinho.isEmpty()) {
            request.setAttribute("mensagem", "Selecione ao menos um filme para finalizar.");
            encaminharPagina(request, response);
            return;
        }

        // Recupera valores das variáveis ou da sessão
        String fData = data_caixa.isEmpty() ? (String) session.getAttribute("data_caixa_sessao") : data_caixa;
        String fCliente = cliente_id.isEmpty() ? (String) session.getAttribute("cliente_id_sessao") : cliente_id;
        String fFunc = funcionario_id.isEmpty() ? (String) session.getAttribute("funcionario_id_sessao") : funcionario_id;
        String fForma = forma_pagamento_id.isEmpty() ? (String) session.getAttribute("forma_pagamento_id_sessao") : forma_pagamento_id;

        Locacao objVenda = new Locacao();
        objVenda.setData_aluguel(LocalDate.parse(fData));
        objVenda.setData_devolucao(LocalDate.parse(fData).plusDays(3));
        objVenda.getCliente().setId_cliente(Integer.valueOf(fCliente));
        objVenda.getFuncionario().setIdfuncionario(Integer.valueOf(fFunc));
        objVenda.getFormaPagamento().setCod_formapagamento(Integer.valueOf(fForma));
        objVenda.setValorTotal(calcularTotalCarrinho(carrinho));

        objVendaDao.salvar(objVenda);
        int idVendaGerada = objVendaDao.getUltimoId();

        for (Caixa item : carrinho) {
            item.getLocacao().setIdaluguel(idVendaGerada);
            objCaixaDao.salvar(item);
        }

        limparSessaoVenda(session);
        request.setAttribute("mensagem", "Venda Finalizada com Sucesso!");
        idcaixa = "0";
        encaminharPagina(request, response);
    }

    protected void adicionarFilme(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<Caixa> carrinho = (List<Caixa>) session.getAttribute("carrinho");
        if (carrinho == null) carrinho = new ArrayList<>();

        if (filme_id != null && !filme_id.isEmpty()) {
            Filme f = objFilmeDao.buscarFilmePorId(Integer.parseInt(filme_id));
            if (f != null) {
                int quantidadeAdicionada = 1;
                try {
                    quantidadeAdicionada = Integer.parseInt(quant);
                    if (quantidadeAdicionada <= 0) quantidadeAdicionada = 1;
                } catch (NumberFormatException e) {
                    quantidadeAdicionada = 1;
                }

                boolean encontrou = false;
                for (Caixa item : carrinho) {
                    if (item.getFilme().getIdfilmes().equals(f.getIdfilmes())) {
                        item.setQuantidade(item.getQuantidade() + quantidadeAdicionada);
                        encontrou = true;
                        break;
                    }
                }

                if (!encontrou) {
                    Caixa novoItem = new Caixa();
                    novoItem.setFilme(f);
                    novoItem.setQuantidade(quantidadeAdicionada);
                    carrinho.add(novoItem);
                }

                request.setAttribute("mensagem", "Item adicionado ao carrinho");
            }
        }

        session.setAttribute("carrinho", carrinho);

        if (estaEditando()) {
            request.setAttribute("opcao", "executarAlterar");
        }

        encaminharPagina(request, response);
    }

    protected void removerFilme(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<Caixa> carrinho = (List<Caixa>) session.getAttribute("carrinho");

        if (carrinho != null && index != null && !index.isEmpty()) {
            int idx = Integer.parseInt(index);
            if (idx >= 0 && idx < carrinho.size()) {
                carrinho.remove(idx);
                request.setAttribute("mensagem", "Item removido do carrinho");
            }
        }

        session.setAttribute("carrinho", carrinho);

        if (estaEditando()) {
            request.setAttribute("opcao", "executarAlterar");
        }

        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("listaVenda", objVendaDao.buscarTodosLocacoes());
        request.setAttribute("listaCliente", objClienteDao.buscarTodosClientes());
        request.setAttribute("listaFilme", objFilmeDao.buscarTodosFilmes());
        request.setAttribute("listaFuncionario", objFuncionarioDao.buscarTodosFuncionarios());
        request.setAttribute("listaFormaPagamento", objFormaPagamentoDao.buscarTodosFormaPagamentos());

        HttpSession session = request.getSession();

        if (session.getAttribute("carrinho") == null) {
            session.setAttribute("carrinho", new ArrayList<Caixa>());
        }
        if (session.getAttribute("etapaVenda") == null) {
            session.setAttribute("etapaVenda", 1);
        }

        // Restaura dados da sessão caso os parâmetros venham vazios
        if (cliente_id.isEmpty() && session.getAttribute("cliente_id_sessao") != null) {
            cliente_id = (String) session.getAttribute("cliente_id_sessao");
        }
        if (funcionario_id.isEmpty() && session.getAttribute("funcionario_id_sessao") != null) {
            funcionario_id = (String) session.getAttribute("funcionario_id_sessao");
        }
        if (forma_pagamento_id.isEmpty() && session.getAttribute("forma_pagamento_id_sessao") != null) {
            forma_pagamento_id = (String) session.getAttribute("forma_pagamento_id_sessao");
        }
        if (data_caixa.isEmpty() && session.getAttribute("data_caixa_sessao") != null) {
            data_caixa = (String) session.getAttribute("data_caixa_sessao");
        }

        List<Caixa> carrinhoAtual = (List<Caixa>) session.getAttribute("carrinho");
        request.setAttribute("valorTotalCarrinho", calcularTotalCarrinho(carrinhoAtual));

        request.setAttribute("idcaixa", idcaixa);
        request.setAttribute("data_caixa", data_caixa);
        request.setAttribute("cliente_id", cliente_id);
        request.setAttribute("funcionario_id", funcionario_id);
        request.setAttribute("forma_pagamento_id", forma_pagamento_id);

        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCaixa.jsp");
        dispacher.forward(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        limparSessaoVenda(request.getSession());
        idcaixa = ""; data_caixa = ""; cliente_id = ""; funcionario_id = ""; forma_pagamento_id = "";
        encaminharPagina(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        session.setAttribute("etapaVenda", 2); // Libera visualização no modo alteração
        request.setAttribute("opcao", "executarAlterar");

        List<Caixa> itensExistentes = objCaixaDao.buscarPorAluguel(Integer.valueOf(idcaixa));
        session.setAttribute("carrinho", itensExistentes);

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<Caixa> carrinho = (List<Caixa>) session.getAttribute("carrinho");

        int id = Integer.valueOf(idcaixa);

        Locacao objVenda = new Locacao();
        objVenda.setIdaluguel(id);
        objVenda.setData_aluguel(LocalDate.parse(data_caixa));
        objVenda.getCliente().setId_cliente(Integer.valueOf(cliente_id));
        objVenda.getFuncionario().setIdfuncionario(Integer.valueOf(funcionario_id));
        objVenda.getFormaPagamento().setCod_formapagamento(Integer.valueOf(forma_pagamento_id));
        objVenda.setValorTotal(calcularTotalCarrinho(carrinho));
        objVendaDao.alterar(objVenda);

        objCaixaDao.excluirPorCaixa(id);
        if (carrinho != null) {
            for (Caixa item : carrinho) {
                item.getLocacao().setIdaluguel(id);
                objCaixaDao.salvar(item);
            }
        }

        limparSessaoVenda(session);
        request.setAttribute("mensagem", "Venda alterada com sucesso");
        idcaixa = ""; data_caixa = ""; cliente_id = ""; funcionario_id = ""; forma_pagamento_id = "";
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        session.setAttribute("etapaVenda", 2);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão da venda #" + idcaixa + " clicando em Confirmar Exclusão");

        List<Caixa> itensExistentes = objCaixaDao.buscarPorAluguel(Integer.valueOf(idcaixa));
        session.setAttribute("carrinho", itensExistentes);

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(idcaixa);
        objCaixaDao.excluirPorCaixa(id);
        Locacao objVenda = new Locacao();
        objVenda.setIdaluguel(id);
        objVendaDao.excluir(objVenda);

        limparSessaoVenda(request.getSession());
        request.setAttribute("mensagem", "Venda excluída com sucesso");
        idcaixa = ""; data_caixa = ""; cliente_id = "";
        encaminharPagina(request, response);
    }

    private void limparSessaoVenda(HttpSession session) {
        session.setAttribute("carrinho", new ArrayList<Caixa>());
        session.setAttribute("etapaVenda", 1);
        session.removeAttribute("cliente_id_sessao");
        session.removeAttribute("funcionario_id_sessao");
        session.removeAttribute("forma_pagamento_id_sessao");
        session.removeAttribute("data_caixa_sessao");
    }
}