
package br.cefetmg.inf.lista02.p1245;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);
        while (sc.hasNext()) {
            int n = sc.nextInt();
            Map<Integer, int[]> mapa = new HashMap<>();

            for (int i = 0; i < n; i++) {
                int tamanho = sc.nextInt();
                char lado = sc.next().charAt(0);

                mapa.putIfAbsent(tamanho, new int[2]);

                if (lado == 'E') mapa.get(tamanho)[0]++;
                else mapa.get(tamanho)[1]++;
            }

            int pares = 0;
            for (int[] lados : mapa.values()) {
                pares += Math.min(lados[0], lados[1]);
            }

            System.out.println(pares);
        }
 
    }
}
