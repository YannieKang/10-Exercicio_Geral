package servico;

import animais.Animal;

public abstract class Servico {
    String descricao;
    double duracaoMin;

    public Servico(String descricao, double duracaoMin) {
        this.descricao = descricao;
        this.duracaoMin = duracaoMin;
    }

    public void calcularCusto(Animal a){

    }

}
