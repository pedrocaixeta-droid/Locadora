/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locarfilmes.modelo.dao;

import com.mycompany.locarfilmes.modelo.entidade.Caixa;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author thall
 */
public class CaixaDao extends GenericoDAO<Caixa>{
 
    public void salvar(Caixa objCaixa){
        String sql = "INSERT INTO filmesporaluguel(filme_id, aluguel_id, quantidade) VALUES(?,?,?)";
        salvar(sql,
               objCaixa.getFilme().getIdfilmes(),
               objCaixa.getLocacao().getIdaluguel(),
               objCaixa.getQuantidade());
    }
 
    public void alterar(Caixa objCaixa){
        String sql = "UPDATE filmesporaluguel SET filme_id=?, aluguel_id=?, quantidade=? WHERE id=?";
        salvar(sql,
               objCaixa.getFilme().getIdfilmes(),
               objCaixa.getLocacao().getIdaluguel(),
               objCaixa.getQuantidade(),
               objCaixa.getId());
    }
 
    public void excluir(Caixa objCaixa){
        String sql = "DELETE FROM filmesporaluguel WHERE id=?";
        salvar(sql, objCaixa.getId());
    }
 
    public void excluirPorCaixa(int idAluguel){
        String sql = "DELETE FROM filmesporaluguel WHERE aluguel_id=?";
        salvar(sql, idAluguel);
    }
 
    public List<Caixa> buscarTodosCaixas(){
        String sql = "SELECT * FROM filmesporaluguel";
        return buscarTodos(sql, new CaixaRowMapper());
    }
 
    public Caixa buscarCaixaPorId(int id){
        String sql = "SELECT * FROM filmesporaluguel WHERE id=?";
        return buscarPorId(sql, new CaixaRowMapper(), id);
    }
 
    public List<Caixa> buscarPorAluguel(int idAluguel){
        List<Caixa> todos = buscarTodosCaixas();
        List<Caixa> filtrados = new ArrayList<>();
 
        for (Caixa item : todos) {
            if (item.getLocacao().getIdaluguel() == idAluguel) {
                filtrados.add(item);
            }
        }
 
        return filtrados;
    }
 
    private static class CaixaRowMapper implements RowMapper<Caixa>{
        FilmeDao filmeDao = new FilmeDao();
        LocacaoDao locacaoDao = new LocacaoDao();
 
        @Override
        public Caixa mapRow(ResultSet rs) throws SQLException {
           Caixa objCaixa = new Caixa();
           objCaixa.setId(rs.getInt("id"));
           objCaixa.setFilme(filmeDao.buscarFilmePorId(rs.getInt("filme_id")));
           objCaixa.getLocacao().setIdaluguel(rs.getInt("aluguel_id"));
           objCaixa.setQuantidade(rs.getInt("quantidade"));
 
           System.out.println("Mapeando o objeto "+objCaixa.toString());
           return objCaixa;
        }
    }
}