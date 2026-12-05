package com.mycompany.locarfilmes.modelo.dao;

import com.mycompany.locarfilmes.modelo.entidade.FormaPagamento;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FormaPagamentoDao extends GenericoDAO<FormaPagamento>{
    public void salvar (FormaPagamento objFormaPagamento){
        String sql = "INSERT INTO formadepagamento(tipo_pagamento) VALUES(?)";
        salvar(sql, objFormaPagamento.getTipo_pagamento());
    }
    public void alterar(FormaPagamento objFormaPagamento){
        String sql= "UPDATE formadepagamento SET tipo_pagamento=? WHERE cod_formapagamento=?";
        salvar(sql,objFormaPagamento.getTipo_pagamento(),objFormaPagamento.getCod_formapagamento());
    }
    public void excluir(FormaPagamento objFormaPagamento){
        String sql= "DELETE FROM formadepagamento WHERE cod_formapagamento=?";
        salvar(sql, objFormaPagamento.getCod_formapagamento());
    }
    
    public List<FormaPagamento> buscarTodosFormaPagamentos(){
        String sql = "SELECT * FROM formadepagamento";
           return  buscarTodos(sql, new FormaPagamentoRowMapper());
    }
    
    public FormaPagamento buscarFormaPagamentoPorId(int id){
        String sql = "SELECT * FROM formadepagamento WHERE cod_formapagamento=?";
           return buscarPorId(sql, new FormaPagamentoRowMapper(), id);
    }
    private static class FormaPagamentoRowMapper implements RowMapper<FormaPagamento>{

        @Override
        public FormaPagamento mapRow(ResultSet rs) throws SQLException {
           FormaPagamento objFormaPagamento = new FormaPagamento();
           objFormaPagamento.setCod_formapagamento(rs.getInt("cod_formapagamento"));
           objFormaPagamento.setTipo_pagamento(rs.getString("tipo_pagamento"));
           
           System.out.println("Mapeando o objeto "+objFormaPagamento.toString());
           
           return objFormaPagamento;
        }
        
    }
}