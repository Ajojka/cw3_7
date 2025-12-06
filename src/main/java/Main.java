import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Podaj liczbę wierszy (n): ");
        int n = skaner.nextInt();
        System.out.print("Podaj liczbę kolumn (m): ");
        int m = skaner.nextInt();

        int[][] macierz = new int[n][m];

        System.out.println("Wpisz elementy macierzy (" + (n * m) + " liczb):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                macierz[i][j] = skaner.nextInt();
            }
        }

        System.out.println("\nMacierz wejściowa:");
        wypiszMacierz(macierz, n, m);

        int[][] transpozycja = new int[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transpozycja[j][i] = macierz[i][j]; 
            }
        }

        System.out.println("\nMacierz transponowana (Wyjście):");
        wypiszMacierz(transpozycja, m, n);
    }

    static void wypiszMacierz(int[][] tab, int wiersze, int kolumny) {
        for (int i = 0; i < wiersze; i++) {
            for (int j = 0; j < kolumny; j++) {
                System.out.print(tab[i][j] + " ");
            }
            System.out.println();
        }
    }
}