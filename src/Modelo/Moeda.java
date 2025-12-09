package Modelo;

public abstract class Moeda {
    // Atributo
    protected double valor; // Usei 'protected' para acesso nas classes filhas.

    // Construtor
    public Moeda(double valor) {
        this.valor = valor;
    }

    // As classes filhas (Dolar, Euro, Real).
    public abstract void info();
    public abstract double converter();

    // Getter para o valor.
    public double getValor() {
        return valor;
    }
}