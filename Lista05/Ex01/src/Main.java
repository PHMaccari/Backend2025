import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        // Criar inimigos
        List<Personagem> inimigos = new ArrayList<>();
        inimigos.add(new Personagem("Orc", 100, 10));
        inimigos.add(new Personagem("Goblin", 50, 5));
        inimigos.add(new Personagem("Lobo", 75, 15));
        inimigos.add(new Personagem("Cavaleiro", 200, 20));
        inimigos.add(new Personagem("Dragão", 500, 50));

        // Criar jogador
        Personagem jogador = new Personagem("Steve", 100, 20);

        // Loop do jogo
        while (jogador.estaVivo() && inimigos.stream().anyMatch(Personagem::estaVivo)) {
            // Jogador ataca inimigo aleatório que ainda esteja vivo
            Personagem alvo;
            do {
                alvo = inimigos.get(random.nextInt(inimigos.size()));
            } while (!alvo.estaVivo());

            System.out.println("\n" + jogador.getNome() + " ataca " + alvo.getNome() + "!");
            jogador.atacar(alvo);

            // Cada inimigo vivo ataca o jogador
            for (Personagem inimigo : inimigos) {
                if (inimigo.estaVivo() && jogador.estaVivo()) {
                    System.out.println(inimigo.getNome() + " ataca " + jogador.getNome() + "!");
                    inimigo.atacar(jogador);
                }
            }
        }

        // Resultado final
        System.out.println("\n===== Fim da Batalha =====");
        if (!jogador.estaVivo()) {
            System.out.println(jogador.getNome() + " foi derrotado!");
        } else {
            System.out.println(jogador.getNome() + " venceu! Todos os inimigos foram derrotados!");
        }
    }
}

