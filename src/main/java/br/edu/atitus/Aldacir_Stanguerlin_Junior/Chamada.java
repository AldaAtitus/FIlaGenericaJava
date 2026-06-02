package br.edu.atitus.Aldacir_Stanguerlin_Junior;

public class Chamada {
    private int numero;
    private String descricao;

    public Chamada(int numero, String descricao) {
        this.numero = numero;
        this.descricao = descricao;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Chamada{numero=" + numero + ", descricao='" + descricao + "'}";
    }
}
