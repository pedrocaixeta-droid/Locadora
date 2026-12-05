package com.mycompany.locarfilmes.controlador;




import com.mycompany.locarfilmes.modelo.dao.GeneroFilmeDao;
import com.mycompany.locarfilmes.servico.WebConstante;
import com.mycompany.locarfilmes.modelo.entidade.GeneroFilme;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/GeneroFilmeControlador")
public class GeneroFilmeControlador extends HttpServlet{
    String idgenero_filme="", nome_genero="", opcao="";
    GeneroFilme objGeneroFilme = new GeneroFilme();
    GeneroFilmeDao objGeneroFilmeDao = new GeneroFilmeDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            idgenero_filme = request.getParameter("idgenero_filme");
            nome_genero = request.getParameter("nome_genero");
            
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
        objGeneroFilme.setNome_genero(nome_genero);
        objGeneroFilmeDao.salvar(objGeneroFilme);
         request.setAttribute("mensagem","Gênero cadastrado com sucesso");
         encaminharPagina(request, response);
    }
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<GeneroFilme> listaGeneroFilme = objGeneroFilmeDao.buscarTodosGeneroFilmes();
        request.setAttribute("listaGeneroFilme", listaGeneroFilme);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroGeneroFilme.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idgenero_filme", idgenero_filme);
        request.setAttribute("nome_genero", nome_genero);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objGeneroFilme.setIdgenero_filme(Integer.valueOf(idgenero_filme));
        objGeneroFilme.setNome_genero(nome_genero);
        objGeneroFilmeDao.alterar(objGeneroFilme);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idgenero_filme", idgenero_filme);
        request.setAttribute("nome_genero", nome_genero);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objGeneroFilme.setIdgenero_filme(Integer.valueOf(idgenero_filme));
        objGeneroFilmeDao.excluir(objGeneroFilme);
        request.setAttribute("mensagem", "Gênero excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idgenero_filme", "0");
        request.setAttribute("nome_genero", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}