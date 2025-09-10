import java.util.Scanner;
public class CountsWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner("This is hemant raj");
        int wordcount = 0;
        while(sc.hasNext()){
            wordcount++;
            sc.next();
        }
        System.out.println(wordcount);
        
    }
    
}
