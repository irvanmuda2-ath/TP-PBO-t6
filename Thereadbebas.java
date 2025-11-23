package praktikumpbo;

public class Thereadbebas {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan jumlah thread: ");
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            new MyThread().start();
        }
    }
}
