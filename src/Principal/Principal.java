package Principal;

import Modelo.*;
import java.util.Scanner;

public class Principal {

    private static Scanner scanner = new Scanner(System.in);
    private static Cofrinho cofrinho = new Cofrinho();

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1: // Adicionar Moeda 
                    adicionarMoeda();
                    break;
                case 2: // Remover Moeda 
                    removerMoeda();
                    break;
                case 3: // Listar Moedas 
                    cofrinho.listagemMoedas();
                    break;
                case 4: // Calcular Total Convertido 
                    double total = cofrinho.totalConvertido();
                    System.out.printf("Total no cofrinho convertido para Real: R$ %.2f\n", total);
                    break;
                case 0:
                    System.out.println("Obrigado por usar o Cofrinho! Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== Cofrinho de Moedas =====");
        System.out.println("1 - Adicionar Moeda");
        System.out.println("2 - Remover Moeda");
        System.out.println("3 - Listar Moedas");
        System.out.println("4 - Calcular Total Convertido (para Real)");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void adicionarMoeda() {
        System.out.println("\n--- Adicionar Moeda ---");
        System.out.println("1 - Real | 2 - Dólar | 3 - Euro");
        System.out.print("Escolha o tipo de moeda: ");
        int tipo = scanner.nextInt();
        System.out.print("Digite o valor da moeda: ");
        double valor = scanner.nextDouble();

        
        Moeda novaMoeda = null; 
        switch (tipo) {
            case 1:
                novaMoeda = new Real(valor);
                break;
            case 2:
                novaMoeda = new Dolar(valor);
                break;
            case 3:
                novaMoeda = new Euro(valor);
                break;
            default:
                System.out.println("Tipo de moeda inválido.");
                return;
        }
        cofrinho.adicionar(novaMoeda);
        System.out.println("Moeda adicionada com sucesso!");
    }
    
    private static void removerMoeda() {
        System.out.println("\n--- Remover Moeda ---");
        System.out.println("1 - Real | 2 - Dólar | 3 - Euro");
        System.out.print("Escolha o tipo de moeda para remover: ");
        int tipo = scanner.nextInt();
        System.out.print("Digite o valor da moeda para remover: ");
        double valor = scanner.nextDouble();

        Moeda moedaParaRemover = null;
        switch (tipo) {
            case 1:
                moedaParaRemover = new Real(valor);
                break;
            case 2:
                moedaParaRemover = new Dolar(valor);
                break;
            case 3:
                moedaParaRemover = new Euro(valor);
                break;
            default:
                System.out.println("Tipo de moeda inválido.");
                return;
        }

     
        if (cofrinho.remover(moedaParaRemover)) {
            System.out.println("Moeda removida com sucesso!");
        } else {
            System.out.println("Moeda não encontrada no cofrinho.");
        }
    }
}