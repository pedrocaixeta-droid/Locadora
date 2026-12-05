package com.mycompany.locarfilmes.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class GenericoDAO<T> {
    
    private int ultimoId;

    public int getUltimoId() {
        return ultimoId;
    }
    
    private ConnectionFactory connectionFactory = ConnectionFactory.getInstance();

    public void salvar(String sql, Object... parametros) {
        Connection conexao = null;
        PreparedStatement preparado = null;
        try {
            conexao = connectionFactory.getConnection();
            preparado = conexao.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            for (int i = 0; i < parametros.length; i++) {
                if (parametros[i] instanceof Calendar) {
                    Calendar calendar = (Calendar) parametros[i];
                    preparado.setTimestamp(i + 1, new java.sql.Timestamp(calendar.getTimeInMillis()));
                } else {
                    preparado.setObject(i + 1, parametros[i]);
                }
            }
            int linhasAfetadas = preparado.executeUpdate();
            if (linhasAfetadas > 0) {
                ResultSet resultado = preparado.getGeneratedKeys();
                if (resultado.next()) {
                    ultimoId = resultado.getInt(1);
                    System.out.println("Ultimo id gerado: " + ultimoId);
                }
                System.out.println("SALVAR SUCESSO!");
            } else {
                System.out.println("SALVAR NÃO EXECUTOU!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparado != null) preparado.close();
                if (conexao != null) conexao.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public List<T> buscarTodos(String sql, RowMapper<T> rowMapper) {
        List<T> entidades = new ArrayList<>();
        Connection conexao = null;
        PreparedStatement preparado = null;
        ResultSet resultado = null;
        try {
            conexao = connectionFactory.getConnection();
            preparado = conexao.prepareStatement(sql);
            resultado = preparado.executeQuery();
            while (resultado.next()) {
                entidades.add(rowMapper.mapRow(resultado));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultado != null) resultado.close();
                if (preparado != null) preparado.close();
                if (conexao != null) conexao.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return entidades;
    }

    public T buscarPorId(String sql, RowMapper<T> rowMapper, Object... parametros) {
        T entidade = null;
        Connection conexao = null;
        PreparedStatement preparado = null;
        ResultSet resultado = null;
        try {
            conexao = connectionFactory.getConnection();
            preparado = conexao.prepareStatement(sql);
            for (int i = 0; i < parametros.length; i++) {
                preparado.setObject(i + 1, parametros[i]);
            }
            resultado = preparado.executeQuery();
            if (resultado.next()) {
                entidade = rowMapper.mapRow(resultado);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultado != null) resultado.close();
                if (preparado != null) preparado.close();
                if (conexao != null) conexao.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return entidade;
    }
}
