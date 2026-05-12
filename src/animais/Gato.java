package animais;

public class Gato extends Animal{
    boolean pelagem;

    public Gato(String nome, double peso, boolean pelagem) {
        super(nome, peso);
        this.pelagem = pelagem;
    }

    public boolean isPelagem() {
        return pelagem;
    }

    public void setPelagem(boolean pelagem) {
        this.pelagem = pelagem;
    }

    public double calcularPrecoBase(){
        double precoBase;
        if (pelagem = true){
            precoBase = 45.00;
        }
        else {
            precoBase = 65.00;
        }
        return precoBase;
    }


}
