package com.mycompany.locarfilmes.modelo.dao;


import com.mycompany.locarfilmes.modelo.entidade.Classificacao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ClassificacaoDao extends GenericoDAO<Classificacao>{
    public void salvar (Classificacao objClassificacao){
        String sql = "INSERT INTO class(classificacao) VALUES(?)";
        salvar(sql, objClassificacao.getClassificacao());
    }
    public void alterar(Classificacao objClassificacao){
        String sql= "UPDATE class SET classificacao=? WHERE cod_class=?";
        salvar(sql,objClassificacao.getClassificacao(),objClassificacao.getCod_class());
    }
    public void excluir(Classificacao objClassificacao){
        String sql= "DELETE FROM class WHERE cod_class=?";
        salvar(sql, objClassificacao.getCod_class());
    }
    
    public List<Classificacao> buscarTodosClassificacoes(){
        String sql = "SELECT * FROM class";
           return  buscarTodos(sql, new ClassificacaoRowMapper());
    }
    
    public Classificacao buscarClassificacaoPorId(int id){
        String sql = "SELECT * FROM class WHERE cod_class=?";
           return buscarPorId(sql, new ClassificacaoRowMapper(), id);
    }
    private static class ClassificacaoRowMapper implements RowMapper<Classificacao>{

        @Override
        public Classificacao mapRow(ResultSet rs) throws SQLException {
           Classificacao objClassificacao = new Classificacao();
           objClassificacao.setCod_class(rs.getInt("cod_class"));
           objClassificacao.setClassificacao(rs.getString("classificacao"));
           
           System.out.println("Mapeando o objeto "+objClassificacao.toString());
           
           return objClassificacao;
        }
        
    }
}