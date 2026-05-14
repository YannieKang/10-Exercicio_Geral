package modelo;

public class Cachorro extends Animal{

    public Cachorro(String nome, double peso) {
        super(nome, peso);
    }

    public String calcularPorte() {
        if (peso <= 10) {
            return "Pequeno";
        } else if (peso <= 25) {
            return "Médio";
        } else {
            return "Grande";
        }
    }

    @Override
    public double calcularPrecoBase() {
        if (peso <= 10) {
            return 40.00;
        } else if (peso <= 25) {
            return 60.00;
        } else {
            return 85.00;
        }
    }

    @Override
    public String toString() {
        String aux = "Cachorro:\n";
        aux += super.toString();
        return aux;
    }
}
