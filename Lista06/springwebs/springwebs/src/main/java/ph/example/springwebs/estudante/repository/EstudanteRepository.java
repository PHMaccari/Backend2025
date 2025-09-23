package ph.example.springwebs.estudante.repository;

import com.exercicios.springweb.estudante.model.Estudante;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class EstudanteRepository {
    private final Map<Integer, Estudante> estudantes = new HashMap<>();

    public void salvar(Estudante estudante) {
        estudantes.put(estudante.getCodigo(), estudante);
    }

    public List<Estudante> listarTodos() {
        return new ArrayList<>(estudantes.values());
    }

    public Estudante buscarPorCodigo(int codigo) {
        return estudantes.get(codigo);
    }
}
