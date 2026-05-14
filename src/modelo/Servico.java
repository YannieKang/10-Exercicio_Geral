package modelo;

import animais.Animal;

public abstract class Servico {
    protected String descricao;
    protected int duracaoMinutos;

    public Servico(String descricao, int duracaoMinutos) {
        this.descricao = descricao;
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public abstract double calcularCusto(Animal animal);

    @Override
    public String toString() {
        String aux = "";
        aux += "Descrição: " + descricao + "\n";
        aux += "Duração: " + duracaoMinutos + " min";
        return aux;
    }

}
