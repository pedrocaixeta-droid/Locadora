package com.mycompany.locarfilmes.controlador;




import com.mycompany.locarfilmes.modelo.dao.MultaDao;
import com.mycompany.locarfilmes.modelo.entidade.Multa;
import com.mycompany.locarfilmes.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/MultaControlador")
public class MultaControlador extends HttpServlet{
    String idmulta="", valor_multa="", motivo="", opcao="";
    Multa objMulta = new Multa();
    MultaDao objMultaDao = new MultaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            idmulta = request.getParameter("idmulta");
            valor_multa = request.getParameter("valor_multa");
            motivo = request.getParameter("motivo");
            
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
        objMulta.setValor_multa(Double.valueOf(valor_multa));
        objMulta.setMotivo(motivo);
        objMultaDao.salvar(objMulta);
         request.setAttribute("mensagem","Multa cadastrada com sucesso");
         encaminharPagina(request, response);
    }
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Multa> listaMulta = objMultaDao.buscarTodosMultas();
        request.setAttribute("listaMulta", listaMulta);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroMulta.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idmulta", idmulta);
        request.setAttribute("valor_multa", valor_multa);
        request.setAttribute("motivo", motivo);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objMulta.setidmulta(Integer.valueOf(idmulta));
        objMulta.setValor_multa(Double.valueOf(valor_multa));
        objMulta.setMotivo(motivo);
        objMultaDao.alterar(objMulta);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idmulta", idmulta);
        request.setAttribute("valor_multa", valor_multa);
        request.setAttribute("motivo", motivo);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objMulta.setidmulta(Integer.valueOf(idmulta));
        objMultaDao.excluir(objMulta);
        request.setAttribute("mensagem", "Multa excluída com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idmulta", "0");
        request.setAttribute("valor_multa", "0");
        request.setAttribute("motivo", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}