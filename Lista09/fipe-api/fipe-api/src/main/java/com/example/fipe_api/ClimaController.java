package com.example.fipe_api;

import com.example.weather.model.WeatherResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.Map;

@RestController
public class ClimaController {

    private final RestClient restClient = RestClient.create();

    private final String apiKey = "SUA_API_KEY_AQUI"; // coloque a sua chave

    @GetMapping("/clima")
    public ClimaResponse getClima(@RequestParam String cidade) {
        // Exemplo de URL da OpenWeather API
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" + cidade + "&appid=" + apiKey + "&lang=pt_br&units=metric";

        Map response = restClient.get()
                .uri(url)
                .retrieve()
                .body(Map.class);

        // Pegar dados da resposta
        String weather = ((Map)((java.util.List)response.get("weather")).get(0)).get("description").toString();
        Map main = (Map) response.get("main");
        Double temp = Double.valueOf(main.get("temp").toString());

        // Criar uma resposta criativa
        String mensagem;
        if (temp > 30) {
            mensagem = "☀️ Está bem quente! Melhor tomar muita água!";
        } else if (temp < 15) {
            mensagem = "❄️ Está friozinho, pega um casaco!";
        } else {
            mensagem = "🌤️ Clima agradável para sair!";
        }

        return new ClimaResponse(cidade, weather + " com " + temp + "°C", mensagem);
    }
}

