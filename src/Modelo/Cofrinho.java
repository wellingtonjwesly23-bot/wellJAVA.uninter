package Modelo;


import java.util.ArrayList;
import java.util.List;

public class Cofrinho {
    // A coleção armazena objetos do tipo Moeda (Polimorfismo)
    private List<Moeda> listaMoedas;

    public Cofrinho() {
        this.listaMoedas = new ArrayList<>();
    }

    // Adiciona a moeda na lista
    public void adicionar(Moeda moeda) {
        this.listaMoedas.add(moeda);
    }

    // Remove a primeira ocorrência da moeda na lista
    public boolean remover(Moeda moeda) {
        
        return this.listaMoedas.remove(moeda);
    }

    // Exibe a informação de cada moeda usando o método polimórfico info()
    public void listagemMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }

        System.out.println("\n--- Moedas no Cofrinho ---");
        for (Moeda moeda : listaMoedas) {
            moeda.info(); // Chamada polimórfica
        }
        System.out.println("--------------------------");
    }

    // Calcula o total convertendo cada moeda para Real
    public double totalConvertido() {
        double total = 0;
        for (Moeda moeda : listaMoedas) {
            // Chamada polimórfica
            total += moeda.converter();
        }
        return total;
    }
}