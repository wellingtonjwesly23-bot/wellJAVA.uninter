package Modelo;

public class Euro extends Moeda {
    
    private static final double TAXA_EURO_REAL = 5.70;

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.printf("Euro - € %.2f\n", this.valor);
        System.out.printf("(Conversão: 1 € = R$ %.2f)\n", TAXA_EURO_REAL);
    }

    @Override
    public double converter() {
        // Converte Euro para Real
        return this.valor * TAXA_EURO_REAL;
    }
}
