package com.mycompany.locarfilmes.modelo.dao;

import com.mycompany.locarfilmes.servico.AppConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/** Conexão JDBC. Em produção, os dados vêm das variáveis configuradas no Render. */
public class ConnectionFactory {

    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = AppConfig.get("DB_URL",
            "jdbc:mysql://localhost:3306/railway?useSSL=false&serverTimezone=UTC");
    private static final String DB_USER = AppConfig.get("DB_USER", "root");
    private static final String DB_PASSWORD = AppConfig.get("DB_PASSWORD", "1234");
    private static ConnectionFactory instance;

    private ConnectionFactory() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("Driver do banco de dados não encontrado. " + ex);
        }
    }

    public static synchronized ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {
        Connection con = getConnection();
        return con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
    }
}
