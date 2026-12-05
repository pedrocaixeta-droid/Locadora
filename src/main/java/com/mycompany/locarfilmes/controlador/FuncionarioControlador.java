package com.mycompany.locarfilmes.controlador;




import com.mycompany.locarfilmes.modelo.dao.FuncionarioDao;
import com.mycompany.locarfilmes.modelo.entidade.Funcionario;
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

@WebServlet(WebConstante.BASE_PATH+"/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet{
    String idfuncionario="", nome="", cargo="", dataNascimento="", cpf="", email="", endereco="", carteiraTrabalho="", telefone="", opcao="";
    Funcionario objFuncionario = new Funcionario();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            idfuncionario = request.getParameter("idfuncionario");
            nome = request.getParameter("nome");
            cargo = request.getParameter("cargo");
            dataNascimento = request.getParameter("dataNascimento");
            cpf = request.getParameter("cpf");
            email = request.getParameter("email");
            endereco = request.getParameter("endereco");
            carteiraTrabalho = request.getParameter("carteiraTrabalho");
            telefone = request.getParameter("telefone");
            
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
        objFuncionario.setNome(nome);
        objFuncionario.setCargo(cargo);
        objFuncionario.setDataNascimento(Date.valueOf(dataNascimento));
        objFuncionario.setCpf(cpf);
        objFuncionario.setEmail(email);
        objFuncionario.setEndereco(endereco);
        objFuncionario.setCarteiraTrabalho(carteiraTrabalho);
        objFuncionario.setTelefone(telefone);
        objFuncionarioDao.salvar(objFuncionario);
         request.setAttribute("mensagem","Funcionário cadastrado com sucesso");
         encaminharPagina(request, response);
    }
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idfuncionario", idfuncionario);
        request.setAttribute("nome", nome);
        request.setAttribute("cargo", cargo);
        request.setAttribute("dataNascimento", dataNascimento);
        request.setAttribute("cpf", cpf);
        request.setAttribute("email", email);
        request.setAttribute("endereco", endereco);
        request.setAttribute("carteiraTrabalho", carteiraTrabalho);
        request.setAttribute("telefone", telefone);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFuncionario.setIdfuncionario(Integer.valueOf(idfuncionario));
        objFuncionario.setNome(nome);
        objFuncionario.setCargo(cargo);
        objFuncionario.setDataNascimento(Date.valueOf(dataNascimento));
        objFuncionario.setCpf(cpf);
        objFuncionario.setEmail(email);
        objFuncionario.setEndereco(endereco);
        objFuncionario.setCarteiraTrabalho(carteiraTrabalho);
        objFuncionario.setTelefone(telefone);
        objFuncionarioDao.alterar(objFuncionario);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("idfuncionario", idfuncionario);
        request.setAttribute("nome", nome);
        request.setAttribute("cargo", cargo);
        request.setAttribute("dataNascimento", dataNascimento);
        request.setAttribute("cpf", cpf);
        request.setAttribute("email", email);
        request.setAttribute("endereco", endereco);
        request.setAttribute("carteiraTrabalho", carteiraTrabalho);
        request.setAttribute("telefone", telefone);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFuncionario.setIdfuncionario(Integer.valueOf(idfuncionario));
        objFuncionarioDao.excluir(objFuncionario);
        request.setAttribute("mensagem", "Funcionário excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idfuncionario", "0");
        request.setAttribute("nome", "");
        request.setAttribute("cargo", "");
        request.setAttribute("dataNascimento", "");
        request.setAttribute("cpf", "");
        request.setAttribute("email", "");
        request.setAttribute("endereco", "");
        request.setAttribute("carteiraTrabalho", "");
        request.setAttribute("telefone", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}