// Number Changing Pyramid

public class Pattern_15 {
    
    public static void main(String[] args) {
        int n = 5; // Height of the pyramid
        int num = 1;

        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" "); 
            }

            // Print numbers in the row
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }

            System.out.println();
        }
    }
}

    

