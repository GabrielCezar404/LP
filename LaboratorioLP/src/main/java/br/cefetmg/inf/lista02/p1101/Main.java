
package br.cefetmg.inf.lista02.p1101;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);
        while (true) {
            int m = sc.nextInt();
            int n = sc.nextInt();

            if (m <= 0 || n <= 0) {
                break;
            }

            int menor = Math.min(m, n);
            int maior = Math.max(m, n);
            int soma = 0;

            for (int i = menor; i <= maior; i++) {
                System.out.print(i + " ");
                soma += i;
            }

            System.out.println("Sum=" + soma);
        }
 
    }
}
