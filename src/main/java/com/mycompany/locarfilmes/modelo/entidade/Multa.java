package com.mycompany.locarfilmes.modelo.entidade;

public class Multa {
    private Integer idmulta;
    private double valor_multa;
    private String motivo;

    public Integer getidmulta() {
        return idmulta;
    }

    public void setidmulta(Integer idmulta) {
        this.idmulta = idmulta;
    }

    public double getValor_multa() {
        return valor_multa;
    }

    public void setValor_multa(double valor_multa) {
        this.valor_multa = valor_multa;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
    
}