package praktikumpbo;

public class Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread anak berjalan... langkah ke-" + i);

            try {
                // jeda 500 ms biar keliatan berjalan bertahap
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread terganggu!");
            }
        }
    }
}


class Thread {
    public static void main(String[] args) {
        
        MyThread t = new MyThread();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread utama... langkah ke-" + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread utama terganggu!");
            }
        }
    }
}
