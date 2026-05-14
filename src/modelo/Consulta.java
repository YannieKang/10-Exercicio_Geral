package modelo;

public class Consulta extends Servico{
    private static final double TAXA_CONSULTA = 35.00;

    public Consulta(int duracaoMinutos) {
        super("Consulta", duracaoMinutos);
    }

    @Override
    public double calcularCusto(Animal animal) {
        return animal.calcularPrecoBase() + TAXA_CONSULTA;
    }
}
