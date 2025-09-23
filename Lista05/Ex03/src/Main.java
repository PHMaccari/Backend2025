import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Cria o repositório de músicas disponíveis
        MusicCloud cloud = new MusicCloud();
        cloud.adicionarMusica(new Musica("Hino do Real Paulista", "Desconhecido"));
        cloud.adicionarMusica(new Musica("Macarena", "Los del Rio"));
        cloud.adicionarMusica(new Musica("Evidências", "Chitãozinho & Xororó"));
        cloud.adicionarMusica(new Musica("Billie Jean", "Michael Jackson"));
        cloud.adicionarMusica(new Musica("Shape of You", "Ed Sheeran"));

        // Cria a playlist
        System.out.print("Digite o nome da sua playlist: ");
        String nomePlaylist = sc.nextLine();
        Playlist playlist = new Playlist(nomePlaylist);

        boolean continuar = true;
        while (continuar) {
            System.out.print("\nDigite o nome da música: ");
            String tituloMusica = sc.nextLine();

            try {
                Musica musica = cloud.buscarMusica(tituloMusica);
                playlist.adicionarMusica(musica);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.print("Deseja adicionar outra música? (s/n): ");
            String resposta = sc.nextLine();
            if (resposta.equalsIgnoreCase("n")) {
                continuar = false;
            }
        }

        // Exibir playlist
        playlist.exibirPlaylist();

        sc.close();
    }
}

