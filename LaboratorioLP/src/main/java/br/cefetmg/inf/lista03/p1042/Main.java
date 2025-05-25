
package br.cefetmg.inf.lista03.p1042;
import java.io.IOException;
import java.util.*; 

public class Main {
    public static void mergeSort(int[] vetor, int inicio, int fim) {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            mergeSort(vetor, inicio, meio);
            mergeSort(vetor, meio + 1, fim);
            merge(vetor, inicio, meio, fim);
        }
    }

    public static void merge(int[] vetor, int inicio, int meio, int fim) {
        int tamanhoEsq = meio - inicio + 1;
        int tamanhoDir = fim - meio;

        int[] esquerda = new int[tamanhoEsq];
        int[] direita = new int[tamanhoDir];

        for (int i = 0; i < tamanhoEsq; ++i)
            esquerda[i] = vetor[inicio + i];
        for (int j = 0; j < tamanhoDir; ++j)
            direita[j] = vetor[meio + 1 + j];

        int i = 0, j = 0, k = inicio;
        while (i < tamanhoEsq && j < tamanhoDir) {
            if (esquerda[i] <= direita[j]) vetor[k++] = esquerda[i++];
            else vetor[k++] = direita[j++];
        }

        while (i < tamanhoEsq) vetor[k++] = esquerda[i++];
        while (j < tamanhoDir) vetor[k++] = direita[j++];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] original = new int[3];

        for (int i = 0; i < 3; i++) original[i] = sc.nextInt();

        int[] ordenado = original.clone();
        mergeSort(ordenado, 0, ordenado.length - 1);

        for (int num : ordenado) System.out.println(num);
        System.out.println();
        for (int num : original) System.out.println(num);
    }
}
