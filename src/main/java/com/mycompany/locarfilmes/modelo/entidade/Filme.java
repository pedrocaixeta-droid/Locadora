package com.mycompany.locarfilmes.modelo.entidade;

public class Filme {
    private Integer idfilmes;
    private String titulo;
    private Integer anoLancamento; // Tipo YEAR mapeado como Integer
    private Double precoAluguel;  // Tipo FLOAT mapeado como Double para o padrão do projeto
    private Integer duracao;

    private Catalogo catalogo = new Catalogo();
    private GeneroFilme generoFilme = new GeneroFilme();
    private Classificacao classificacao = new Classificacao();

    public Integer getIdfilmes() {
        return idfilmes;
    }

    public void setIdfilmes(Integer idfilmes) {
        this.idfilmes = idfilmes;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public Double getPrecoAluguel() {
        return precoAluguel;
    }

    public void setPrecoAluguel(Double precoAluguel) {
        this.precoAluguel = precoAluguel;
    }

    public Integer getDuracao() {
        return duracao;
    }

    public void setDuracao(Integer duracao) {
        this.duracao = duracao;
    }

    public Catalogo getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(Catalogo catalogo) {
        this.catalogo = catalogo;
    }

    public GeneroFilme getGeneroFilme() {
        return generoFilme;
    }

    public void setGeneroFilme(GeneroFilme generoFilme) {
        this.generoFilme = generoFilme;
    }

    public Classificacao getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(Classificacao classificacao) {
        this.classificacao = classificacao;
    }

  
    public Integer getidfilmes() {
        return idfilmes;
    }

    public void setidfilmes(Integer idfilmes) {
        this.idfilmes = idfilmes;
    }
}