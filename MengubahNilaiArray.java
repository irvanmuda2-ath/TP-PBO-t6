package praktikumpbo;

public class MengubahNilaiArray {
    
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        // Buat mencari nilai mobilnya
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Toyota";
                System.out.println("Nilai baru pada indeks tersebut: " + mobil[i]);
            }
        }
    }
}
   
