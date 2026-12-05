package com.mycompany.locarfilmes.modelo.entidade;

import java.util.Date;

public class Cliente {
    private Integer id_cliente;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String endereco;
    private Date DATA_NASCIMENTO;

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Date getDATA_NASCIMENTO() {
        return DATA_NASCIMENTO;
    }

    public void setDATA_NASCIMENTO(Date DATA_NASCIMENTO) {
        this.DATA_NASCIMENTO = DATA_NASCIMENTO;
    }
    
}