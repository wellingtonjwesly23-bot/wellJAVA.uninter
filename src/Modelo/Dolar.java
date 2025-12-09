package Modelo;

public class Dolar extends Moeda {
    
    private static final double TAXA_DOLAR_REAL = 5.25; 

    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.printf("Dólar - US$ %.2f\n", this.valor);
        System.out.printf("(Conversão: 1 US$ = R$ %.2f)\n", TAXA_DOLAR_REAL);
    }

    @Override
    public double converter() {
        // Converte Dólar para Real
        return this.valor * TAXA_DOLAR_REAL;
    }
}