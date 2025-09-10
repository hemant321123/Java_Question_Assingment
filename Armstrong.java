public class Armstrong {
    public static void main(String[] args) {
        int num = 1234;
        int len =0;
        int sum =0;
        while(num!=0){
            len++;
            num = num / 10;
        }
        while(num!=0){
            int last = num % 10;
            int exp = len;
            int power = 1;
            for(int i = 0; i< exp; i++){
            power*=last;
            
        }
        sum+=power;

        }
    }
    
}
