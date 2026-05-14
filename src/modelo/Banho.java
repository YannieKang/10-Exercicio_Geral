package modelo;

public class Banho extends Servico{
    private static final double TAXA_POR_MINUTO = 0.50;

    public Banho(int duracaoMinutos) {
        super("Banho", duracaoMinutos);
    }

    @Override
    public double calcularCusto(Animal animal) {
        return animal.calcularPrecoBase() + (duracaoMinutos * TAXA_POR_MINUTO);
    }
}
