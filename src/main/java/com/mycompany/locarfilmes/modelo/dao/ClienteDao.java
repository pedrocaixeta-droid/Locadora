package com.mycompany.locarfilmes.modelo.dao;


import com.mycompany.locarfilmes.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ClienteDao extends GenericoDAO<Cliente>{
    public void salvar (Cliente objCliente){
        String sql = "INSERT INTO cliente(nome, cpf, telefone, email, endereco, DATA_NASCIMENTO) VALUES(?,?,?,?,?,?)";
        salvar(sql, objCliente.getNome(),objCliente.getCpf(),objCliente.getTelefone(),objCliente.getEmail(),objCliente.getEndereco(),objCliente.getDATA_NASCIMENTO());
    }
    public void alterar(Cliente objCliente){
        String sql= "UPDATE cliente SET nome=?, cpf=?, telefone=?, email=?, endereco=?, DATA_NASCIMENTO=? WHERE id_cliente=?";
        salvar(sql,objCliente.getNome(),objCliente.getCpf(),objCliente.getTelefone(),objCliente.getEmail(),objCliente.getEndereco(),objCliente.getDATA_NASCIMENTO(),objCliente.getId_cliente());
    }
    public void excluir(Cliente objCliente){
        String sql= "DELETE FROM cliente WHERE id_cliente=?";
        salvar(sql, objCliente.getId_cliente());
    }
    
    public List<Cliente> buscarTodosClientes(){
        String sql = "SELECT * FROM cliente";
           return  buscarTodos(sql, new ClienteRowMapper());
    }
    
    public Cliente buscarClientePorId(int id){
        String sql = "SELECT * FROM cliente WHERE id_cliente=?";
           return buscarPorId(sql, new ClienteRowMapper(), id);
    }
    private static class ClienteRowMapper implements RowMapper<Cliente>{

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
           Cliente objCliente = new Cliente();
           objCliente.setId_cliente(rs.getInt("id_cliente"));
           objCliente.setNome(rs.getString("nome"));
           objCliente.setCpf(rs.getString("cpf"));
           objCliente.setTelefone(rs.getString("telefone"));
           objCliente.setEmail(rs.getString("email"));
           objCliente.setEndereco(rs.getString("endereco"));
           objCliente.setDATA_NASCIMENTO(rs.getDate("DATA_NASCIMENTO"));
           
           System.out.println("Mapeando o objeto "+objCliente.toString());
           
           return objCliente;
        }
        
    }
}