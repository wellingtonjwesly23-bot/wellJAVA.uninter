package Modelo;

public class Real extends Moeda {
    public Real(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.printf("Real - R$ %.2f\n", this.valor);
    }

    @Override
    public double converter() {
        // Conversão: 1 Real = 1 Real
        return this.valor;
    }
}