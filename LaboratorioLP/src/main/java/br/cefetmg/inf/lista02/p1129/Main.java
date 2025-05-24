
package br.cefetmg.inf.lista02.p1129;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);

        while (true) {
            int n = sc.nextInt();
            if (n == 0) break;

            for (int i = 0; i < n; i++) {
                int[] tons = new int[5];
                int marcadas = 0;
                int marcada = -1;

                for (int j = 0; j < 5; j++) {
                    tons[j] = sc.nextInt();
                    if (tons[j] <= 127) {
                        marcadas++;
                        marcada = j;
                    }
                }

                if (marcadas == 1) {
                    System.out.println((char) ('A' + marcada));
                } else {
                    System.out.println("*");
                }
            }
        }
 
    }
}
