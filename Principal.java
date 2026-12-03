import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        MapaInicial mapa = new MapaInicial();
        Localidades localidades = new Localidades();
        Legenda legenda = new Legenda();
        Mapas mapas = new Mapas();

        int opcao;

        do {
            System.out.println("\n===== INTRODUÇÃO =====");
            System.out.println("Este programa permite visualizar áreas do município");
            System.out.println("e explorar suas características geográficas através do relevo.");
            System.out.println("======================");

            System.out.println("\n===== MAPA DE RELEVO DE ROLANTE =====");
            System.out.println("1 - Visualizar mapa principal");
            System.out.println("2 - Escolher área");
            System.out.println("3 - Informações do relevo");
            System.out.println("4 - Legenda");
            System.out.println("5 - Sair");

            System.out.printf("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    mapa.mostrarMapa();
                    break;

                case 2:
                    localidades.escolherArea(scanner, mapas);
                    break;

                case 3:
                    System.out.println("Informações do relevo ainda não disponíveis.");
                    break;

                case 4:
                    legenda.mostraLegenda();
                    break;

                case 5:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        scanner.close();
    }
}

