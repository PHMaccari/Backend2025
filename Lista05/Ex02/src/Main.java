import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criar lista de barcos
        List<Barco> barcos = new ArrayList<>();
        barcos.add(new Barco("Barco 1", 2));
        barcos.add(new Barco("Barco 2", 5));
        barcos.add(new Barco("Barco 3", 7));
        barcos.add(new Barco("Barco 4", 12));
        barcos.add(new Barco("Barco 5", 20));

        // Criar portos
        PortoPequeno portoPequeno = new PortoPequeno("porto pequeno");
        PortoGrande portoGrande = new PortoGrande("porto grande");

        // Atracar barcos
        for (Barco barco : barcos) {
            // Tenta atracar primeiro no porto pequeno
            if (barco.getTamanho() <= 10) {
                portoPequeno.atracarBarco(barco);
            } else {
                portoGrande.atracarBarco(barco);
            }
        }
    }
}

