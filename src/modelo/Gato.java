package modelo;

public class Gato extends Animal{
    private String tipoPelagem;

    public Gato(String nome, double peso, String tipoPelagem) {
        super(nome, peso);
        this.tipoPelagem = tipoPelagem;
    }

    public String getTipoPelagem() {
        return tipoPelagem;
    }

    @Override
    public double calcularPrecoBase() {
        if (tipoPelagem.equalsIgnoreCase("pelo longo")) {
            return 65.00;
        }
        return 45.00;
    }

    @Override
    public String toString() {
        String aux = "Gato\n";
        aux += super.toString();
        return aux;
    }


}
