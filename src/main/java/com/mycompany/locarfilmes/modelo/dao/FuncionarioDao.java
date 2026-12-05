package com.mycompany.locarfilmes.modelo.dao;


import com.mycompany.locarfilmes.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDao extends GenericoDAO<Funcionario>{
    public void salvar (Funcionario objFuncionario){
        String sql = "INSERT INTO funcionario(nome, cargo, dataNascimento, cpf, email, endereco, carteiraTrabalho, telefone) VALUES(?,?,?,?,?,?,?,?)";
        salvar(sql, objFuncionario.getNome(),objFuncionario.getCargo(),objFuncionario.getDataNascimento(),objFuncionario.getCpf(),objFuncionario.getEmail(),objFuncionario.getEndereco(),objFuncionario.getCarteiraTrabalho(),objFuncionario.getTelefone());
    }
    public void alterar(Funcionario objFuncionario){
        String sql= "UPDATE funcionario SET nome=?, cargo=?, dataNascimento=?, cpf=?, email=?, endereco=?, carteiraTrabalho=?, telefone=? WHERE idfuncionario=?";
        salvar(sql,objFuncionario.getNome(),objFuncionario.getCargo(),objFuncionario.getDataNascimento(),objFuncionario.getCpf(),objFuncionario.getEmail(),objFuncionario.getEndereco(),objFuncionario.getCarteiraTrabalho(),objFuncionario.getTelefone(),objFuncionario.getIdfuncionario());
    }
    public void excluir(Funcionario objFuncionario){
        String sql= "DELETE FROM funcionario WHERE idfuncionario=?";
        salvar(sql, objFuncionario.getIdfuncionario());
    }
    
    public List<Funcionario> buscarTodosFuncionarios(){
        String sql = "SELECT * FROM funcionario";
           return  buscarTodos(sql, new FuncionarioRowMapper());
    }
    
    public Funcionario buscarFuncionarioPorId(int id){
        String sql = "SELECT * FROM funcionario WHERE idfuncionario=?";
           return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }
    private static class FuncionarioRowMapper implements RowMapper<Funcionario>{

        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
           Funcionario objFuncionario = new Funcionario();
           objFuncionario.setIdfuncionario(rs.getInt("idfuncionario"));
           objFuncionario.setNome(rs.getString("nome"));
           objFuncionario.setCargo(rs.getString("cargo"));
           objFuncionario.setDataNascimento(rs.getDate("dataNascimento"));
           objFuncionario.setCpf(rs.getString("cpf"));
           objFuncionario.setEmail(rs.getString("email"));
           objFuncionario.setEndereco(rs.getString("endereco"));
           objFuncionario.setCarteiraTrabalho(rs.getString("carteiraTrabalho"));
           objFuncionario.setTelefone(rs.getString("telefone"));
           
           System.out.println("Mapeando o objeto "+objFuncionario.toString());
           
           return objFuncionario;
        }
        
    }
}