public class Personagem {
    private String nome;
    private int vida;
    private int ataque;

    public Personagem(String nome, int vida, int ataque) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void receberDano(int dano) {
        if (!estaVivo()) {
            return;
        }

        vida -= dano;
        if (vida <= 0) {
            vida = 0;
            System.out.println(nome + " foi derrotado!");
        }
    }

    public void atacar(Personagem alvo) {
        if (!estaVivo()) {
            return;
        }

        if (!alvo.estaVivo()) {
            System.out.println(nome + " tentou atacar " + alvo.getNome() + ", mas o ataque falhou (já está derrotado).");
            return;
        }

        alvo.receberDano(this.ataque);
    }
}
