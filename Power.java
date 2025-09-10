import java.util.Scanner;
public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base :- ");
        int n = sc.nextInt();
        System.out.print("Enter exponent :- ");
        int m = sc.nextInt();
        int power = 1;
        for(int i = 0; i< m; i++){
            power*=n;
            
        }
        System.out.println(" Power is : " + power);
       
        


    }
        
}
    


