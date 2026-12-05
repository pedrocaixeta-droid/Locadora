package com.mycompany.locarfilmes.modelo.dao;


import com.mycompany.locarfilmes.modelo.entidade.Catalogo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CatalogoDao extends GenericoDAO<Catalogo>{
    public void salvar (Catalogo objCatalogo){
        String sql = "INSERT INTO catalogo(nome_catalogo) VALUES(?)";
        salvar(sql, objCatalogo.getNome_catalogo());
    }
    public void alterar(Catalogo objCatalogo){
        String sql= "UPDATE catalogo SET nome_catalogo=? WHERE id_catalogo=?";
        salvar(sql,objCatalogo.getNome_catalogo(),objCatalogo.getId_catalogo());
    }
    public void excluir(Catalogo objCatalogo){
        String sql= "DELETE FROM catalogo WHERE id_catalogo=?";
        salvar(sql, objCatalogo.getId_catalogo());
    }
    
    public List<Catalogo> buscarTodosCatalogos(){
        String sql = "SELECT * FROM catalogo";
           return  buscarTodos(sql, new CatalogoRowMapper());
    }
    
    public Catalogo buscarCatalogoPorId(int id){
        String sql = "SELECT * FROM catalogo WHERE id_catalogo=?";
           return buscarPorId(sql, new CatalogoRowMapper(), id);
    }
    private static class CatalogoRowMapper implements RowMapper<Catalogo>{

        @Override
        public Catalogo mapRow(ResultSet rs) throws SQLException {
           Catalogo objCatalogo = new Catalogo();
           objCatalogo.setId_catalogo(rs.getInt("id_catalogo"));
           objCatalogo.setNome_catalogo(rs.getString("nome_catalogo"));
           
           System.out.println("Mapeando o objeto "+objCatalogo.toString());
           
           return objCatalogo;
        }
        
    }
}