package br.edu.atitus.Aldacir_Stanguerlin_Junior;

import java.util.ArrayList;

public class Fila<T> {
    private ArrayList<T> itens = new ArrayList<>();

    // Método para adicionar um elemento ao final da fila
    public void adicionar(T objeto) {
        itens.add(objeto);
    }

    // Método para retornar e remover o primeiro elemento da fila
    public T proximo() {
        if (vazia()) {
            return null;
        }
        return itens.remove(0);
    }

    // Método para retornar o primeiro elemento sem remover
    public T primeiro() {
        if (vazia()) {
            return null;
        }
        return itens.get(0);
    }

    // Verifica se a fila está vazia
    public boolean vazia() {
        return itens.isEmpty();
    }

    // Retorna a quantidade de elementos na fila
    public int quantidade() {
        return itens.size();
    }

    // Lista todos os elementos da fila
    public void listar() {
        if (vazia()) {
            System.out.println("Fila vazia!");
            return;
        }

        System.out.println("Elementos da fila:");
        for (int i = 0; i < itens.size(); i++) {
            System.out.println((i + 1) + " - " + itens.get(i).toString());
        }
    }
}
