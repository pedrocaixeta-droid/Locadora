package com.mycompany.locarfilmes.controlador;




import com.mycompany.locarfilmes.modelo.dao.CatalogoDao;
import com.mycompany.locarfilmes.modelo.entidade.Catalogo;


import com.mycompany.locarfilmes.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/CatalogoControlador")
public class CatalogoControlador extends HttpServlet{
    String id_catalogo="", nome_catalogo="", opcao="";
    Catalogo objCatalogo = new Catalogo();
    CatalogoDao objCatalogoDao = new CatalogoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            id_catalogo = request.getParameter("id_catalogo");
            nome_catalogo = request.getParameter("nome_catalogo");
            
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
        objCatalogo.setNome_catalogo(nome_catalogo);
        objCatalogoDao.salvar(objCatalogo);
         request.setAttribute("mensagem","Catálogo cadastrado com sucesso");
         encaminharPagina(request, response);
    }
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Catalogo> listaCatalogo = objCatalogoDao.buscarTodosCatalogos();
        request.setAttribute("listaCatalogo", listaCatalogo);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCatalogo.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("id_catalogo", id_catalogo);
        request.setAttribute("nome_catalogo", nome_catalogo);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCatalogo.setId_catalogo(Integer.valueOf(id_catalogo));
        objCatalogo.setNome_catalogo(nome_catalogo);
        objCatalogoDao.alterar(objCatalogo);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("id_catalogo", id_catalogo);
        request.setAttribute("nome_catalogo", nome_catalogo);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCatalogo.setId_catalogo(Integer.valueOf(id_catalogo));
        objCatalogoDao.excluir(objCatalogo);
        request.setAttribute("mensagem", "Catálogo excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("id_catalogo", "0");
        request.setAttribute("nome_catalogo", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}