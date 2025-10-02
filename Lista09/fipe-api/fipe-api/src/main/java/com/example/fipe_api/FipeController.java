package com.example.fipe_api;

import com.example.fipe_api.CarroRequest;
import com.example.fipe_api.CarroResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/fipe")
public class FipeController {

    private final RestClient restClient = RestClient.create();

    @PostMapping
    public CarroResponse consultarValor(@RequestBody CarroRequest carro) {
        // Passo 1: Descobrir a marca, modelo e ano na API da FIPE
        // Exemplo de endpoint: https://parallelum.com.br/fipe/api/v1/carros/marcas

        // Aqui você teria que navegar pela API: pegar ID da marca -> ID do modelo -> código do ano
        // Para simplificação do exercício, vamos simular a chamada direta com valores fixos

        String url = "https://parallelum.com.br/fipe/api/v1/carros/marcas/21/modelos/4828/anos/2023-1";

        // A resposta dessa API contém o campo "Valor" e "MesReferencia"
        var response = restClient.get()
                .uri(url)
                .retrieve()
                .body(FipeApiResponse.class);

        return new CarroResponse(response.getValorAsDouble(), response.getMesReferencia());
    }

    // Classe interna apenas para mapear a resposta da API FIPE
    static class FipeApiResponse {
        private String Valor;
        private String MesReferencia;

        public String getValor() { return Valor; }
        public void setValor(String valor) { Valor = valor; }

        public String getMesReferencia() { return MesReferencia; }
        public void setMesReferencia(String mesReferencia) { MesReferencia = mesReferencia; }

        public Double getValorAsDouble() {
            // Valor vem no formato "R$ 50.000,00", então precisamos limpar
            String numero = Valor.replace("R$","")
                    .replace(".","")
                    .replace(",",".")
                    .trim();
            return Double.parseDouble(numero);
        }
    }
}

