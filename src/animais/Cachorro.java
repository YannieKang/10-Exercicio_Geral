package animais;

public class Cachorro extends Animal{

    public Cachorro(String nome, double peso) {
        super(nome, peso);
    }

    public double calcularPrecoBase(){
        double precoBase;
        if (peso <= 10){
            precoBase = 40.00;
        }
        else if (peso <= 25) {
            precoBase = 60.00;
        }
        else {
            precoBase = 85.00;
        }
        return precoBase;
    }
}
