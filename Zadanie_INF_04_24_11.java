import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void wypelnijTablice(int[] tablica) {
        Random random = new Random();

        for (int i = 0; i < tablica.length; i++) {
            tablica[i] = random.nextInt(100) + 1;
        }
    }

    public static int wyszukaj(int[] tablica, int szukana) {
        int n = tablica.length;

        int[] pomocnicza = new int[n + 1];

        for (int i = 0; i < n; i++) {
            pomocnicza[i] = tablica[i];
        }

        pomocnicza[n] = szukana;

        int i = 0;

        while (pomocnicza[i] != szukana) {
            i++;
        }

        if (i == n) {
            return -1;
        }

        return i;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int N = 50;
        int[] tablica = new int[N];

        wypelnijTablice(tablica);

        System.out.println("Zawartosc tablicy:");
        for (int i = 0; i < tablica.length; i++) {
            System.out.print(tablica[i]);

            if (i < tablica.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.print("\nPodaj liczbe do wyszukania: ");
        int szukana = scanner.nextInt();

        int wynik = wyszukaj(tablica, szukana);

        if (wynik != -1) {
            System.out.println("Liczba zostala znaleziona pod indeksem: " + wynik);
        } else {
            System.out.println("Nie znaleziono podanej liczby w tablicy.");
        }

        scanner.close();
    }
}
