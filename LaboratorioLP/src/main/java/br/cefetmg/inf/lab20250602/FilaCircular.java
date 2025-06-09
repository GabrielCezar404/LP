
package br.cefetmg.inf.lab20250602;


public class FilaCircular {
    class Fila {
        private Character[] itens;
        private int inicio, fim, quantidade;

        public Fila() {
            criar(10);
        }

        public Fila(int tamanho) {
            criar(tamanho);
        }

        private void criar(int tamanho) {
            itens = new Character[tamanho];
            inicio = 0;
            fim = 0;
            quantidade = 0;
        }

        public void enfileirar(char item) {
            if (quantidade == itens.length) {
                aumentarCapacidade();
            }

            itens[fim] = item;
            fim = (fim + 1) % itens.length;
            quantidade++;
        }

        private void aumentarCapacidade() {
            Character[] novosItens = new Character[itens.length + 10];
            for (int i = 0; i < quantidade; i++) {
                novosItens[i] = itens[(inicio + i) % itens.length];
            }
            itens = novosItens;
            inicio = 0;
            fim = quantidade;
        }

        public Character desenfileirar() {
            if (estaVazia())
                return null;

            Character item = itens[inicio];
            inicio = (inicio + 1) % itens.length;
            quantidade--;
            return item;
        }

        public boolean estaVazia() {
            return quantidade == 0;
        }

        public Character frente() {
            return estaVazia() ? null : itens[inicio];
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
        FilaCircular programa = new FilaCircular();
        ConsoleProgram console = programa.new ConsoleProgram();
        console.executar();
    }
}
