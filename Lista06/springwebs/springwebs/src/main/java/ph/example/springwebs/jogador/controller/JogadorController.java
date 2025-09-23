package ph.example.springwebs.jogador.controller;

import com.exercicios.springweb.jogador.model.Jogador;
import ph.example.springwebs.jogador.service.JogadorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ph/example/springwebs/jogador")
public class JogadorController {
    private final JogadorService jogadorService;

    public JogadorController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }

    @GetMapping("/{time}/{posicao}")
    public Jogador gerar(@PathVariable String time, @PathVariable String posicao) {
        return jogadorService.gerarJogador(time, posicao);
    }
}

