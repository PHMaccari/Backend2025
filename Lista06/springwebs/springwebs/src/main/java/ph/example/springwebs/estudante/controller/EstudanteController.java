package ph.example.springwebs.estudante.controller;

import com.exercicios.springweb.estudante.model.Estudante;
import ph.example.springwebs.estudante.repository.EstudanteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {
    private final EstudanteRepository repo;

    public EstudanteController(EstudanteRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Estudante salvar(@RequestBody Estudante estudante) {
        repo.salvar(estudante);
        return estudante;
    }

    @GetMapping
    public List<Estudante> listar() {
        return repo.listarTodos();
    }

    @GetMapping("/{codigo}")
    public Estudante buscarPorCodigo(@PathVariable int codigo) {
        return repo.buscarPorCodigo(codigo);
    }
}

