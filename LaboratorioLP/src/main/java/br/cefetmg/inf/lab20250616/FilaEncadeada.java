
package br.cefetmg.inf.lab20250616;


public class FilaEncadeada implements Fila{
    private class No {
        int valor;
        No proximo;
        No(int valor) {
            this.valor = valor;
        }
    }

    private No inicio, fim;
    private int tamanho;

    public void enfileirar(int item) {
        No novo = new No(item);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        tamanho++;
    }

    public Integer desenfileirar() {
        if (estaVazia()) return null;
        int valor = inicio.valor;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        tamanho--;
        return valor;
    }

    public Integer obterNoInicio() {
        if (estaVazia()) return null;
        return inicio.valor;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }
}
