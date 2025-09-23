package ph.example.springwebs.jogador.service;

import com.exercicios.springweb.jogador.model.Jogador;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class JogadorService {
    private final List<String> nomes = List.of("Ronaldo", "Pelé", "Neymar", "Romário");
    private final List<String> sobrenomes = List.of("Fenômeno", "Júnior", "Silva", "Souza");

    public Jogador gerarJogador(String time, String posicao) {
        Random random = new Random();
        String nome = nomes.get(random.nextInt(nomes.size()));
        String sobrenome = sobrenomes.get(random.nextInt(sobrenomes.size()));
        int idade = 18 + random.nextInt(20);

        return new Jogador(nome, sobrenome, idade, posicao, time);
    }
}

