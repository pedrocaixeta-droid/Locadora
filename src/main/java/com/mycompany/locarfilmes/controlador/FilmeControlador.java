package com.mycompany.locarfilmes.controlador;

import com.mycompany.locarfilmes.modelo.entidade.Filme;
import com.mycompany.locarfilmes.modelo.dao.FilmeDao;
import com.mycompany.locarfilmes.modelo.dao.CatalogoDao;
import com.mycompany.locarfilmes.modelo.dao.GeneroFilmeDao;
import com.mycompany.locarfilmes.modelo.dao.ClassificacaoDao;
import com.mycompany.locarfilmes.modelo.entidade.Catalogo;
import com.mycompany.locarfilmes.modelo.entidade.Classificacao;
import com.mycompany.locarfilmes.modelo.entidade.GeneroFilme;
import com.mycompany.locarfilmes.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/FilmeControlador")
public class FilmeControlador extends HttpServlet{
    String idfilmes="", titulo="", anoLancamento="", precoAluguel="", duracao="", catalogo_id="", genero_id="", classificacao_id="", opcao="";
    Filme objFilme = new Filme();
    FilmeDao objFilmeDao = new FilmeDao();
    CatalogoDao objCatalogoDao = new CatalogoDao();
    GeneroFilmeDao objGeneroFilmeDao = new GeneroFilmeDao();
    ClassificacaoDao objClassificacaoDao = new ClassificacaoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            idfilmes = request.getParameter("idfilmes");
            titulo = request.getParameter("titulo");
            anoLancamento = request.getParameter("anoLancamento");
            precoAluguel = request.getParameter("precoAluguel");
            duracao = request.getParameter("duracao");
            catalogo_id = request.getParameter("catalogo_id");
            genero_id = request.getParameter("genero_id");
            classificacao_id = request.getParameter("classificacao_id");
            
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
        objFilme.setTitulo(titulo);
        objFilme.setAnoLancamento(Integer.valueOf(anoLancamento));
        objFilme.setPrecoAluguel(Double.valueOf(precoAluguel));
        objFilme.setDuracao(Integer.valueOf(duracao));
        objFilme.getCatalogo().setId_catalogo(Integer.valueOf(catalogo_id));
        objFilme.getGeneroFilme().setIdgenero_filme(Integer.valueOf(genero_id));
        objFilme.getClassificacao().setCod_class(Integer.valueOf(classificacao_id));
        objFilmeDao.salvar(objFilme);
        request.setAttribute("mensagem","Filme cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Filme> listaFilme = objFilmeDao.buscarTodosFilmes();
        request.setAttribute("listaFilme", listaFilme);
        
        List<Catalogo> listaCatalogo = objCatalogoDao.buscarTodosCatalogos();
        request.setAttribute("listaCatalogo", listaCatalogo);

        List<GeneroFilme> listaGeneroFilme = objGeneroFilmeDao.buscarTodosGeneroFilmes();
        request.setAttribute("listaGeneroFilme", listaGeneroFilme);

        List<Classificacao> listaClassificacao = objClassificacaoDao.buscarTodosClassificacoes();
        request.setAttribute("listaClassificacao", listaClassificacao);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFilme.jsp");
        dispacher.forward(request, response);
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idfilmes", idfilmes);
        request.setAttribute("titulo", titulo);
        request.setAttribute("anoLancamento", anoLancamento);
        request.setAttribute("precoAluguel", precoAluguel);
        request.setAttribute("duracao", duracao);
        request.setAttribute("catalogo_id", catalogo_id);
        request.setAttribute("genero_id", genero_id);
        request.setAttribute("classificacao_id", classificacao_id);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFilme.setIdfilmes(Integer.valueOf(idfilmes));
        objFilme.setTitulo(titulo);
        objFilme.setAnoLancamento(Integer.valueOf(anoLancamento));
        objFilme.setPrecoAluguel(Double.valueOf(precoAluguel));
        objFilme.setDuracao(Integer.valueOf(duracao));
        objFilme.getCatalogo().setId_catalogo(Integer.valueOf(catalogo_id));
        objFilme.getGeneroFilme().setIdgenero_filme(Integer.valueOf(genero_id));
        objFilme.getClassificacao().setCod_class(Integer.valueOf(classificacao_id));
        objFilmeDao.alterar(objFilme);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idfilmes", idfilmes);
        request.setAttribute("titulo", titulo);
        request.setAttribute("anoLancamento", anoLancamento);
        request.setAttribute("precoAluguel", precoAluguel);
        request.setAttribute("duracao", duracao);
        request.setAttribute("catalogo_id", catalogo_id);
        request.setAttribute("genero_id", genero_id);
        request.setAttribute("classificacao_id", classificacao_id);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFilme.setIdfilmes(Integer.valueOf(idfilmes));
        objFilmeDao.excluir(objFilme);
        request.setAttribute("mensagem", "Filme excluído com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idfilmes", "");
        request.setAttribute("titulo", "");
        request.setAttribute("anoLancamento", "");
        request.setAttribute("precoAluguel", "");
        request.setAttribute("duracao", "");
        request.setAttribute("catalogo_id", "");
        request.setAttribute("genero_id", "");
        request.setAttribute("classificacao_id", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}