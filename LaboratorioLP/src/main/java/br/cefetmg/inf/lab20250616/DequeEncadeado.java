
package br.cefetmg.inf.lab20250616;

public class DequeEncadeado implements Deque{
    private class No {
        int valor;
        No anterior, proximo;
        No(int valor) {
            this.valor = valor;
        }
    }

    private No inicio, fim;
    private int tamanho;

    public void inserirNoInicio(int item) {
        No novo = new No(item);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
        tamanho++;
    }

    public void inserirNoFim(int item) {
        No novo = new No(item);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    public Integer removerPrimeiro() {
        if (estaVazia()) return null;
        int valor = inicio.valor;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
        tamanho--;
        return valor;
    }

    public Integer removerUltimo() {
        if (estaVazia()) return null;
        int valor = fim.valor;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
        tamanho--;
        return valor;
    }

    public Integer obterPrimeiro() {
        if (estaVazia()) return null;
        return inicio.valor;
    }

    public Integer obterUltimo() {
        if (estaVazia()) return null;
        return fim.valor;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }
}
