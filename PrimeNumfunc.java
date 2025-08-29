import java.util.*;


public class PrimeNumfunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a num to check prime");
        int num =sc.nextInt();
        boolean isPrime = true;

        if(num<=1){
            isPrime=false;
        }else{
            for(int i=2;i<=num/2;i++){
                if(num%i ==0){
                    isPrime = false;
                    break;
                }
            }
        }

 if(isPrime){
    System.out.println(num+"Its a prime");
 }
 else{
    System.out.println(num+"Its not a prime");
 }
    }
    
}
