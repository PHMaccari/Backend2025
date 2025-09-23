package ph.example.springwebs.Viagem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ViagemController {

    @GetMapping("/recomendar")
    public String recomendar(@RequestParam String clima, @RequestParam String estilo) {
        if (clima.equals("calor") && estilo.equals("natureza")) {
            return "Rio de Janeiro";
        } else if (clima.equals("frio") && estilo.equals("historia")) {
            return "Gramado";
        } else if (clima.equals("calor") && estilo.equals("praia")) {
            return "Fernando de Noronha";
        } else if (clima.equals("frio") && estilo.equals("aventura")) {
            return "Bariloche";
        }
        return "Destino não encontrado";
    }
}

