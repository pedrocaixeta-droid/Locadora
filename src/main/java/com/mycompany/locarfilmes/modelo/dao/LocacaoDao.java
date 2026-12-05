package com.mycompany.locarfilmes.modelo.dao;

import com.mycompany.locarfilmes.modelo.entidade.Locacao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class LocacaoDao extends GenericoDAO<Locacao>{
    public void salvar(Locacao objLocacao){
        String sql = "INSERT INTO aluguel(data_aluguel, data_devolucao_prev, cliente_id, funcionario_id, forma_pagamento_id, valor_total) VALUES(?,?,?,?,?,?)";
        salvar(sql, 
               java.sql.Date.valueOf(objLocacao.getData_aluguel()), 
               java.sql.Date.valueOf(objLocacao.getData_devolucao()), 
               objLocacao.getCliente().getId_cliente(), 
               objLocacao.getFuncionario().getIdfuncionario(), 
               objLocacao.getFormaPagamento().getCod_formapagamento(),
               objLocacao.getValorTotal());
    }
    public void alterar(Locacao objLocacao){
        
        Double valorParaSalvar = objLocacao.getValorTotal();
        if (valorParaSalvar == null) {
            Locacao existente = buscarLocacaoPorId(objLocacao.getIdaluguel());
            if (existente != null) {
                valorParaSalvar = existente.getValorTotal();
            }
        }
 
        String sql= "UPDATE aluguel SET data_aluguel=?, data_devolucao_prev=?, cliente_id=?, funcionario_id=?, forma_pagamento_id=?, valor_total=? WHERE idaluguel=?";
        salvar(sql, 
               java.sql.Date.valueOf(objLocacao.getData_aluguel()), 
               java.sql.Date.valueOf(objLocacao.getData_devolucao()), 
               objLocacao.getCliente().getId_cliente(), 
               objLocacao.getFuncionario().getIdfuncionario(), 
               objLocacao.getFormaPagamento().getCod_formapagamento(),
               valorParaSalvar,
               objLocacao.getIdaluguel());
    }
    public void excluir(Locacao objLocacao){
        String sql= "DELETE FROM aluguel WHERE idaluguel=?";
        salvar(sql, objLocacao.getIdaluguel());
    }
    
    public List<Locacao> buscarTodosLocacoes(){
        String sql = "SELECT * FROM aluguel";
           return  buscarTodos(sql, new LocacaoRowMapper());
    }
    
    public Locacao buscarLocacaoPorId(int id){
        String sql = "SELECT * FROM aluguel WHERE idaluguel=?";
           return buscarPorId(sql, new LocacaoRowMapper(), id);
    }
    private static class LocacaoRowMapper implements RowMapper<Locacao>{
        ClienteDao clienteDao = new ClienteDao();
        FuncionarioDao funcionarioDao = new FuncionarioDao();
        FormaPagamentoDao formaPagamentoDao = new FormaPagamentoDao();
        
        @Override
        public Locacao mapRow(ResultSet rs) throws SQLException {
           Locacao objLocacao = new Locacao();
           objLocacao.setIdaluguel(rs.getInt("idaluguel"));
           
           if(rs.getDate("data_aluguel") != null) {
               objLocacao.setData_aluguel(rs.getDate("data_aluguel").toLocalDate());
           }
           if(rs.getDate("data_devolucao_prev") != null) {
               objLocacao.setData_devolucao(rs.getDate("data_devolucao_prev").toLocalDate());
           }
           
           double valor = rs.getDouble("valor_total");
           if (!rs.wasNull()) {
               objLocacao.setValorTotal(valor);
           }
           
           objLocacao.setCliente(clienteDao.buscarClientePorId(rs.getInt("cliente_id")));
           objLocacao.setFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("funcionario_id")));
           objLocacao.setFormaPagamento(formaPagamentoDao.buscarFormaPagamentoPorId(rs.getInt("forma_pagamento_id")));
           
           System.out.println("Mapeando o objeto "+objLocacao.toString());
           return objLocacao;
        }
    }
}