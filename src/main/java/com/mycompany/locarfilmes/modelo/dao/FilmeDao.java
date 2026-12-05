package com.mycompany.locarfilmes.modelo.dao;


import com.mycompany.locarfilmes.modelo.entidade.Filme;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FilmeDao extends GenericoDAO<Filme>{
    public void salvar (Filme objFilme){
        String sql = "INSERT INTO filmes(titulo, anoLancamento, precoAluguel, duracao, catalogo_id, genero_id, classificacao_id) VALUES(?,?,?,?,?,?,?)";
        salvar(sql, objFilme.getTitulo(), objFilme.getAnoLancamento(), objFilme.getPrecoAluguel(), objFilme.getDuracao(), objFilme.getCatalogo().getId_catalogo(), objFilme.getGeneroFilme().getIdgenero_filme(), objFilme.getClassificacao().getCod_class());
    }
    public void alterar(Filme objFilme){
        String sql= "UPDATE filmes SET titulo=?, anoLancamento=?, precoAluguel=?, duracao=?, catalogo_id=?, genero_id=?, classificacao_id=? WHERE idfilmes=?";
        salvar(sql, objFilme.getTitulo(), objFilme.getAnoLancamento(), objFilme.getPrecoAluguel(), objFilme.getDuracao(), objFilme.getCatalogo().getId_catalogo(), objFilme.getGeneroFilme().getIdgenero_filme(), objFilme.getClassificacao().getCod_class(), objFilme.getIdfilmes());
    }
    public void excluir(Filme objFilme){
        String sql= "DELETE FROM filmes WHERE idfilmes=?";
        salvar(sql, objFilme.getIdfilmes());
    }
    
    public List<Filme> buscarTodosFilmes(){
        String sql = "SELECT * FROM filmes";
           return  buscarTodos(sql, new FilmeRowMapper());
    }
    
    public Filme buscarFilmePorId(int id){
        String sql = "SELECT * FROM filmes WHERE idfilmes=?";
           return buscarPorId(sql, new FilmeRowMapper(), id);
    }
    private static class FilmeRowMapper implements RowMapper<Filme>{
        CatalogoDao catalogoDao = new CatalogoDao();
        GeneroFilmeDao generoFilmeDao = new GeneroFilmeDao();
        ClassificacaoDao classificacaoDao = new ClassificacaoDao();
        
        @Override
        public Filme mapRow(ResultSet rs) throws SQLException {
           Filme objFilme = new Filme();
           objFilme.setIdfilmes(rs.getInt("idfilmes"));
           objFilme.setTitulo(rs.getString("titulo"));
           objFilme.setAnoLancamento(rs.getInt("anoLancamento"));
           objFilme.setPrecoAluguel(rs.getDouble("precoAluguel"));
           objFilme.setDuracao(rs.getInt("duracao"));
           
           objFilme.setCatalogo(catalogoDao.buscarCatalogoPorId(rs.getInt("catalogo_id")));
           objFilme.setGeneroFilme(generoFilmeDao.buscarGeneroFilmePorId(rs.getInt("genero_id")));
           objFilme.setClassificacao(classificacaoDao.buscarClassificacaoPorId(rs.getInt("classificacao_id")));
           
           System.out.println("Mapeando o objeto "+objFilme.toString());
           return objFilme;
        }
    }
}