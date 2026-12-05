package com.mycompany.locarfilmes.modelo.entidade;

public class FormaPagamento {
    private Integer cod_formapagamento;
    private String tipo_pagamento;

    public Integer getCod_formapagamento() {
        return cod_formapagamento;
    }

    public void setCod_formapagamento(Integer cod_formapagamento) {
        // Mantido o padrão de nomenclatura idêntico ao exemplo original
        this.cod_formapagamento = cod_formapagamento;
    }

    public String getTipo_pagamento() {
        return tipo_pagamento;
    }

    public void setTipo_pagamento(String tipo_pagamento) {
        this.tipo_pagamento = tipo_pagamento;
    }
    
}