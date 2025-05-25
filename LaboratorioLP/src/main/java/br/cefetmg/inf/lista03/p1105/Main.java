
package br.cefetmg.inf.lista03.p1105;
import java.io.IOException;
import java.util.*; 

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int B = sc.nextInt();
            int N = sc.nextInt();
            if (B == 0 && N == 0) break;

            int[] reservas = new int[B + 1]; // índice 1 a B
            for (int i = 1; i <= B; i++) reservas[i] = sc.nextInt();

            for (int i = 0; i < N; i++) {
                int D = sc.nextInt();
                int C = sc.nextInt();
                int V = sc.nextInt();
                reservas[D] -= V;
                reservas[C] += V;
            }

            boolean possivel = true;
            for (int i = 1; i <= B; i++) {
                if (reservas[i] < 0) {
                    possivel = false;
                    break;
                }
            }

            System.out.println(possivel ? "S" : "N");
        }     
        
 
    }
}
