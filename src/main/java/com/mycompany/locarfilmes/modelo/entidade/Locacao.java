package com.mycompany.locarfilmes.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Locacao {
    private Integer idaluguel;
    private LocalDate data_aluguel;
    private LocalDate data_devolucao;
    private Double valorTotal; // NOVO: guarda o valor total da venda
    
    private Cliente cliente = new Cliente();
    private Funcionario funcionario = new Funcionario();
    private FormaPagamento formaPagamento = new FormaPagamento();
    private List<Caixa> itens = new ArrayList<>();
    public Integer getIdaluguel() {
        return idaluguel;
    }
    public void setIdaluguel(Integer idaluguel) {
        this.idaluguel = idaluguel;
    }
    public LocalDate getData_aluguel() {
        return data_aluguel;
    }
    public void setData_aluguel(LocalDate data_aluguel) {
        this.data_aluguel = data_aluguel;
    }
    public LocalDate getData_devolucao() {
        return data_devolucao;
    }
    public void setData_devolucao(LocalDate data_devolucao) {
        this.data_devolucao = data_devolucao;
    }
    public Double getValorTotal() {
        return valorTotal;
    }
    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Funcionario getFuncionario() {
        return funcionario;
    }
    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }
    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
    public List<Caixa> getItens() {
        return itens;
    }
    public void setItens(List<Caixa> itens) {
        this.itens = itens;
    }
    
    public String getDataAluguelFormatada() {
        if (data_aluguel == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data_aluguel.format(formatter);
    }
    public String getDataDevolucaoFormatada() {
        if (data_devolucao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data_devolucao.format(formatter);
    }
    
    
    public Integer getidlocacao() {
        return idaluguel;
    }
    public void setidlocacao(Integer idaluguel) {
        this.idaluguel = idaluguel;
    }
}
 