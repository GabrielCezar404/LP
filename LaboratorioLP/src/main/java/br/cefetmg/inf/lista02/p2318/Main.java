
package br.cefetmg.inf.lista02.p2318;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
 
 
       Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3];

        for (int i = 0; i < 3; ++i)
            for (int j = 0; j < 3; ++j)
                a[i][j] = sc.nextInt();

        int soma = 0;

        for (int i = 0; i < 3; ++i)
            if ((a[i][0] != 0 && a[i][1] != 0 && a[i][2] != 0))
                soma = a[i][0] + a[i][1] + a[i][2];

        for (int j = 0; j < 3; ++j)
            if ((a[0][j] != 0 && a[1][j] != 0 && a[2][j] != 0))
                soma = a[0][j] + a[1][j] + a[2][j];

        if ((a[0][0] != 0 && a[1][1] != 0 && a[2][2] != 0))
            soma = a[0][0] + a[1][1] + a[2][2];

        if ((a[0][2] != 0 && a[1][1] != 0 && a[2][0] != 0))
            soma = a[0][2] + a[1][1] + a[2][0];

        if (soma == 0) {
            for (int i = 0; i < 3; ++i)
                for (int j = 0; j < 3; ++j)
                    soma += a[i][j];
            soma /= 2;
        }

        boolean mudou;
        do {
            mudou = false;
            for (int i = 0; i < 3; ++i) {
                int countZero = 0, posZero = -1, somaAtual = 0;
                for (int j = 0; j < 3; ++j) {
                    if (a[i][j] == 0) {
                        countZero++;
                        posZero = j;
                    } else {
                        somaAtual += a[i][j];
                    }
                }
                if (countZero == 1) {
                    a[i][posZero] = soma - somaAtual;
                    mudou = true;
                }
            }

            for (int j = 0; j < 3; ++j) {
                int countZero = 0, posZero = -1, somaAtual = 0;
                for (int i = 0; i < 3; ++i) {
                    if (a[i][j] == 0) {
                        countZero++;
                        posZero = i;
                    } else {
                        somaAtual += a[i][j];
                    }
                }
                if (countZero == 1) {
                    a[posZero][j] = soma - somaAtual;
                    mudou = true;
                }
            }
        } while (mudou);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(a[i][j]);
                if (j < 2) System.out.print(" "); 
            }
            System.out.println(); 
        } 
    }
}
