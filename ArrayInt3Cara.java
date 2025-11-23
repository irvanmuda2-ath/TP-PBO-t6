package praktikumpbo;

public class ArrayInt3Cara {
    
    
    public static void main(String[] args) {

        // Deklarasi array dengan panjang tertentu
        int[] array1 = new int[5];
        
        // Isi elemen array
        array1[0] = 10;
        array1[1] = 20;
        array1[2] = 30;
        array1[3] = 40;
        array1[4] = 50;


        // Inisialisasi langsung dengan nilai
        int[] array2 = {5, 10, 15, 20, 25};


        // Menggunakan keyword new + nilai awal
        int array3[] = new int[]{100, 200, 300};

        // ================================
        // Tampilkan hasil dari ketiga array
        System.out.println("Isi array1:");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i] + " ");
        }

        System.out.println("\n\nIsi array2:");
        for (int i = 0; i < array2.length; i++) {
            System.out.print(array2[i] + " ");
        }

        System.out.println("\n\nIsi array3:");
        for (int i = 0; i < array3.length; i++) {
            System.out.print(array3[i] + " ");
        }

        System.out.println();
    }

}