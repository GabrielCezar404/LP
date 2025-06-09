
package br.cefetmg.inf.lab20250602;
import java.io.IOException;

public class FilaEncadeada {
    class No {
        Character valor;
        No proximo;

        No(Character valor) {
            this.valor = valor;
            this.proximo = null;
        }
    }

    class Fila {
        private No inicio;
        private No fim;
        private int quantidade;

        public Fila() {
            criar();
        }

        private void criar() {
            inicio = fim = null;
            quantidade = 0;
        }

        public void enfileirar(char item) {
            No novo = new No(item);
            if (estaVazia()) {
                inicio = fim = novo;
            } else {
                fim.proximo = novo;
                fim = novo;
            }
            quantidade++;
        }

        public Character desenfileirar() {
            if (estaVazia())
                return null;

            Character valor = inicio.valor;
            inicio = inicio.proximo;
            if (inicio == null) {
                fim = null;
            }
            quantidade--;
            return valor;
        }

        public boolean estaVazia() {
            return quantidade == 0;
        }

        public Character frente() {
            return estaVazia() ? null : inicio.valor;
        }

        public int quantidadeDeItens() {
            return quantidade;
        }
    }

    class ConsoleProgram {
        public void executar() {
            Fila fila = new Fila();

            System.out.println(fila.quantidadeDeItens());

            fila.enfileirar('a');
            fila.enfileirar('b');
            fila.enfileirar('c');

            System.out.println(fila.quantidadeDeItens());

            while (!fila.estaVazia()) {
                System.out.println(fila.desenfileirar());
            }

            System.out.println(fila.quantidadeDeItens());
        }
    }

    public static void main(String[] args) {
        FilaEncadeada programa = new FilaEncadeada();
        ConsoleProgram console = programa.new ConsoleProgram();
        console.executar();
    }
}

