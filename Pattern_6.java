// REVERSE RIGHT HALF PYRAMID 

public class Pattern_6 {
    
    
    public static void main(String[] args) {
        int n = 5; 

        for (int i = n; i >= 1; i--) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}


