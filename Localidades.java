
import java.util.Scanner;

public class Localidades {

    public void escolherArea(Scanner scanner, Mapas mapas) {

        System.out.println("\n===== ESCOLHA UMA LOCALIDADE =====");

        System.out.println("1 - Centro");
        System.out.println("2 - Rio Branco");
        System.out.println("3 - Alto Rolantinho");
        System.out.println("4 - Rolantinho");
        System.out.println("5 - Alto Rolante");
        System.out.println("6 - Boa Esperança");
        System.out.println("7 - Fazenda Passos");
        System.out.println("8 - Campinas");
        System.out.println("9 - Ilha Nova");
        System.out.println("10 - Mascarado");
        System.out.println("11 - Morro Grande");
        System.out.println("12 - Morro da Figueira");
        System.out.println("13 - Cantagalo");
        System.out.println("14 - Santo Antônio");
        System.out.println("15 - Piccadilly");
        System.out.println("16 - Grassmann");
        System.out.println("17 - Areia");
        System.out.println("18 - Colônia");
        System.out.println("19 - Linha Reichert");
        System.out.println("20 - Imocaca");

        System.out.printf("\nEscolha uma localidade: ");
        int opcao = scanner.nextInt();

        System.out.printf("\nEscolha o nível de zoom:\n");
        System.out.println("1 - 100%");
        System.out.println("2 - 135%");
        System.out.println("3 - 150%");

        System.out.printf("Opção: ");
        int escolhaZoom = scanner.nextInt();

        int zoom = 0;

        if (escolhaZoom == 1) {
            zoom = 100;
        } else if (escolhaZoom == 2) {
            zoom = 135;
        } else if (escolhaZoom == 3) {
            zoom = 150;
        } else {
            System.out.println("Zoom inválido!");
            return;
        }

        mapas.mostrarMapa(opcao, zoom);
    }
}
