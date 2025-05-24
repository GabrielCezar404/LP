
package br.cefetmg.inf.lista02.p1071;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int soma = 0;

        int inicio = Math.min(x, y) + 1;
        int fim = Math.max(x, y);

        for (int i = inicio; i < fim; i++) {
            if (i % 2 != 0) {
                soma += i;
            }
        }

        System.out.println(soma);
 
    }
}
