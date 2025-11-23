package praktikumpbo;

import java.util.Scanner;

public class AdanH {
    

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = in.nextInt();

        int[] arr = new int[n];

        // b. Input elemen
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = in.nextInt();
        }

        // c. Nilai terbesar & terkecil
        int max = arr[0], min = arr[0], idxMax = 0, idxMin = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) { max = arr[i]; idxMax = i; }
            if (arr[i] < min) { min = arr[i]; idxMin = i; }
        }

        System.out.println("Nilai terbesar: " + max + " pada indeks " + idxMax);
        System.out.println("Nilai terkecil: " + min + " pada indeks " + idxMin);

        // d. Jumlah semua elemen
        int total = 0;
        for (int x : arr) total += x;

        double rata = (double) total / n;
        System.out.println("Rata-rata: " + rata);

        // e. Jumlah elemen berindeks ganjil
        int sumGanjil = 0;
        for (int i = 1; i < n; i += 2) sumGanjil += arr[i];

        System.out.println("Jumlah indeks ganjil: " + sumGanjil);

        // f. Jumlah indeks genap
        int sumGenap = 0;
        for (int i = 0; i < n; i += 2) sumGenap += arr[i];

        System.out.println("Jumlah indeks genap: " + sumGenap);

        // g. Check ganjil/genap
        int cek = sumGanjil + sumGenap;
        if (cek % 2 == 0) System.out.println("Penjumlahan e+f adalah Genap");
        else System.out.println("Penjumlahan e+f adalah Ganjil");

        // h. Urutkan
        java.util.Arrays.sort(arr);
        System.out.println("Array setelah diurutkan:");
        for (int x : arr) System.out.print(x + " ");
    }
}
