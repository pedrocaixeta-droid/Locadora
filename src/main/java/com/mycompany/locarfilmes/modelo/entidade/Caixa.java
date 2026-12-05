/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locarfilmes.modelo.entidade;

/**
 *
 * @author thall
 */
public class Caixa {
     private Integer id;
    private Filme filme = new Filme();
    private Locacao locacao = new Locacao();
    private Integer quantidade;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Filme getFilme() {
        return filme;
    }
    public void setFilme(Filme filme) {
        this.filme = filme;
    }
    public Locacao getLocacao() {
        return locacao;
    }
    public void setLocacao(Locacao locacao) {
        this.locacao = locacao;
    }
    public Integer getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
    
}
