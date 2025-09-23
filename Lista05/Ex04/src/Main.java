import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada da postagem
        System.out.print("Titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Descrição: ");
        String descricao = sc.nextLine();
        System.out.print("Tipo (texto/imagem/video): ");
        String tipoStr = sc.nextLine().toUpperCase();
        TipoPostagem tipo = TipoPostagem.valueOf(tipoStr);

        Postagem postagem = new Postagem(titulo, descricao, tipo);

        // Teste MyBook
        PlataformaSocial myBook = new MyBook();
        try {
            myBook.compartilharPostagem(postagem);
        } catch (Exception e) {
            System.out.println("Ocorreu um erro no MyBook: " + e.getMessage());
        }

        // Teste Fotogram
        PlataformaSocial fotogram = new Fotogram();
        try {
            fotogram.compartilharImagem(postagem);
        } catch (Exception e) {
            System.out.println("Ocorreu um erro no Fotogram: " + e.getMessage());
        }

        // Teste AnyTube
        PlataformaSocial anyTube = new AnyTube();
        try {
            anyTube.compartilharVideo(postagem);
        } catch (Exception e) {
            System.out.println("Ocorreu um erro no AnyTube: " + e.getMessage());
        }

        sc.close();
    }
}

