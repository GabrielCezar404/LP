
package br.cefetmg.inf.lista02.p2542;
import java.io.IOException;
import java.util.*; 

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);
        while (sc.hasNext()) {
            int n = sc.nextInt();
            int m = sc.nextInt(), l = sc.nextInt();
            int[][] marcos = new int[m][n];
            int[][] leonardo = new int[l][n];

            for (int i = 0; i < m; i++)
                for (int j = 0; j < n; j++)
                    marcos[i][j] = sc.nextInt();

            for (int i = 0; i < l; i++)
                for (int j = 0; j < n; j++)
                    leonardo[i][j] = sc.nextInt();

            int cm = sc.nextInt() - 1;
            int cl = sc.nextInt() - 1;
            int a = sc.nextInt() - 1;

            if (marcos[cm][a] > leonardo[cl][a])
                System.out.println("Marcos");
            else if (marcos[cm][a] < leonardo[cl][a])
                System.out.println("Leonardo");
            else
                System.out.println("Empate");
        }
 
    }
}
