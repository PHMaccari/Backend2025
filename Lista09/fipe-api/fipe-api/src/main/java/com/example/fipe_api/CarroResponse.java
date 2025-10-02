package com.example.fipe_api;

public class CarroResponse {
    private Double valor;
    private String mes;

    public CarroResponse(Double valor, String mes){
        this.valor = valor;
        this.mes = mes;
    }

    //Getters
    public Double getValor() {return valor;}
    public String getMes() {return mes;}
}
