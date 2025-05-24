
package br.cefetmg.inf.lista02.p1435;
import java.io.IOException;
import java.util.Scanner; 

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);
        StringBuilder saida = new StringBuilder();

        while (true) {
            int n = sc.nextInt();
            if (n == 0) break;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    int min = i;
                    if (j < min) min = j;
                    if (n - 1 - i < min) min = n - 1 - i;
                    if (n - 1 - j < min) min = n - 1 - j;
                    int valor = min + 1;

                    if (j == 0) {
                        saida.append(String.format("%3d", valor));
                    } else {
                        saida.append(String.format(" %3d", valor));
                    }
                }
                saida.append("\n");
            }
            saida.append("\n");
        }

        System.out.print(saida);
        sc.close();
 
    }
}
