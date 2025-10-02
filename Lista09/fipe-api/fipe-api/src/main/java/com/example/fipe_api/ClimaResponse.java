package com.example.fipe_api;

public class ClimaResponse {
    private String cidade;
    private String clima;
    private String mensagem;

    public ClimaResponse(String cidade, String clima, String mensagem) {
        this.cidade = cidade;
        this.clima = clima;
        this.mensagem = mensagem;
    }

    public String getCidade() { return cidade; }
    public String getClima() { return clima; }
    public String getMensagem() { return mensagem; }
}

