
package br.cefetmg.inf.lista02.p2163;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt(); 

        int[][] terreno = new int[n][m];

       
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                terreno[i][j] = sc.nextInt();
            }
        }

        
        for (int i = 1; i < n - 1; i++) {
            for (int j = 1; j < m - 1; j++) {
                if (terreno[i][j] == 42 &&
                    terreno[i - 1][j - 1] == 7 &&
                    terreno[i - 1][j] == 7 &&
                    terreno[i - 1][j + 1] == 7 &&
                    terreno[i][j - 1] == 7 &&
                    terreno[i][j + 1] == 7 &&
                    terreno[i + 1][j - 1] == 7 &&
                    terreno[i + 1][j] == 7 &&
                    terreno[i + 1][j + 1] == 7) {
                    
                    
                    System.out.println((i + 1) + " " + (j + 1));
                    return;
                }
            }
        }


        System.out.println("0 0");
    }
}
