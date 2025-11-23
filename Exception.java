package praktikumpbo;

import java.util.Scanner;

public class Exception {
    
public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Jumlah data: ");
        int n = in.nextInt();
        double[] arr = new double[n];
        double total = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan bilangan: ");
            arr[i] = in.nextDouble();
            total += arr[i];
        }
        System.out.println("Rata-rata: " + (total / n));
    }
}
