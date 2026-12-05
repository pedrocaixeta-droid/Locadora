package com.mycompany.locarfilmes.controlador;





import com.mycompany.locarfilmes.modelo.dao.ClassificacaoDao;
import com.mycompany.locarfilmes.modelo.entidade.Classificacao;

import com.mycompany.locarfilmes.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/ClassificacaoControlador")
public class ClassificacaoControlador extends HttpServlet{
    String cod_class="", classificacao="", opcao="";
    Classificacao objClassificacao = new Classificacao();
    ClassificacaoDao objClassificacaoDao = new ClassificacaoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            cod_class = request.getParameter("cod_class");
            classificacao = request.getParameter("classificacao");
            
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
        objClassificacao.setClassificacao(classificacao);
        objClassificacaoDao.salvar(objClassificacao);
         request.setAttribute("mensagem","Classificação cadastrada com sucesso");
         encaminharPagina(request, response);
    }
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Classificacao> listaClassificacao = objClassificacaoDao.buscarTodosClassificacoes();
        request.setAttribute("listaClassificacao", listaClassificacao);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroClassificacao.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("cod_class", cod_class);
        request.setAttribute("classificacao", classificacao);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objClassificacao.setCod_class(Integer.valueOf(cod_class));
        objClassificacao.setClassificacao(classificacao);
        objClassificacaoDao.alterar(objClassificacao);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("cod_class", cod_class);
        request.setAttribute("classificacao", classificacao);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objClassificacao.setCod_class(Integer.valueOf(cod_class));
        objClassificacaoDao.excluir(objClassificacao);
        request.setAttribute("mensagem", "Classificação excluída com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("cod_class", "0");
        request.setAttribute("classificacao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}