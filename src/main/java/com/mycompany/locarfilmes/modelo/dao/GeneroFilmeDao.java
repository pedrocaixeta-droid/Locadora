package com.mycompany.locarfilmes.modelo.dao;


import com.mycompany.locarfilmes.modelo.entidade.GeneroFilme;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class GeneroFilmeDao extends GenericoDAO<GeneroFilme>{
    public void salvar (GeneroFilme objGeneroFilme){
        String sql = "INSERT INTO genero_filme(nome_genero) VALUES(?)";
        salvar(sql, objGeneroFilme.getNome_genero());
    }
    public void alterar(GeneroFilme objGeneroFilme){
        String sql= "UPDATE genero_filme SET nome_genero=? WHERE idgenero_filme=?";
        salvar(sql,objGeneroFilme.getNome_genero(),objGeneroFilme.getIdgenero_filme());
    }
    public void excluir(GeneroFilme objGeneroFilme){
        String sql= "DELETE FROM genero_filme WHERE idgenero_filme=?";
        salvar(sql, objGeneroFilme.getIdgenero_filme());
    }
    
    public List<GeneroFilme> buscarTodosGeneroFilmes(){
        String sql = "SELECT * FROM genero_filme";
           return  buscarTodos(sql, new GeneroFilmeRowMapper());
    }
    
    public GeneroFilme buscarGeneroFilmePorId(int id){
        String sql = "SELECT * FROM genero_filme WHERE idgenero_filme=?";
           return buscarPorId(sql, new GeneroFilmeRowMapper(), id);
    }
    private static class GeneroFilmeRowMapper implements RowMapper<GeneroFilme>{

        @Override
        public GeneroFilme mapRow(ResultSet rs) throws SQLException {
           GeneroFilme objGeneroFilme = new GeneroFilme();
           objGeneroFilme.setIdgenero_filme(rs.getInt("idgenero_filme"));
           objGeneroFilme.setNome_genero(rs.getString("nome_genero"));
           
           System.out.println("Mapeando o objeto "+objGeneroFilme.toString());
           
           return objGeneroFilme;
        }
        
    }
}