package com.mycompany.locarfilmes.modelo.dao;


import com.mycompany.locarfilmes.modelo.entidade.Multa;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MultaDao extends GenericoDAO<Multa>{
    public void salvar (Multa objMulta){
        String sql = "INSERT INTO multa(valor_multa, motivo) VALUES(?,?)";
        salvar(sql, objMulta.getValor_multa(),objMulta.getMotivo());
    }
    public void alterar(Multa objMulta){
        String sql= "UPDATE multa SET valor_multa=?, motivo=? WHERE idmulta=?";
        salvar(sql,objMulta.getValor_multa(),objMulta.getMotivo(),objMulta.getidmulta());
    }
    public void excluir(Multa objMulta){
        String sql= "DELETE FROM multa WHERE idmulta=?";
        salvar(sql, objMulta.getidmulta());
    }
    
    public List<Multa> buscarTodosMultas(){
        String sql = "SELECT * FROM multa";
           return  buscarTodos(sql, new MultaRowMapper());
    }
    
    public Multa buscarMultaPorId(int id){
        String sql = "SELECT * FROM multa WHERE idmulta=?";
           return buscarPorId(sql, new MultaRowMapper(), id);
    }
    private static class MultaRowMapper implements RowMapper<Multa>{

        @Override
        public Multa mapRow(ResultSet rs) throws SQLException {
           Multa objMulta = new Multa();
           objMulta.setidmulta(rs.getInt("idmulta"));
           objMulta.setValor_multa(rs.getDouble("valor_multa"));
           objMulta.setMotivo(rs.getString("motivo"));
           
           System.out.println("Mapeando o objeto "+objMulta.toString());
           
           return objMulta;
        }
        
    }
}