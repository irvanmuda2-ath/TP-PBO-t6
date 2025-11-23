package praktikumpbo;

public class LoopingArray2 {
    
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        System.out.println("For biasa:");
        for (int i = 0; i < age.length; i++)
            System.out.print(age[i] + " ");

        System.out.println("\nEnhanced for:");
        for (int x : age)
            System.out.print(x + " ");
    }
}
