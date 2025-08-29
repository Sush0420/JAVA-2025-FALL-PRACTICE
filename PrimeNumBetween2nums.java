import java.util.*;



public class PrimeNumBetween2nums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number:");
        int num1= sc.nextInt();
        System.out.println("Enter 2nd number:");
        int num2 = sc.nextInt();
        primeNum(num1, num2);

    }

    static  void primeNum(int a, int b){
        if(a<=1 && b<=1){
            System.out.println("Not a Prime");
        }
        for(int i=2; i<=a/2;i++){
            for(int j=2;j<=b/2;j++){
                if(a%2==0 || b % 2 == 0){
                    System.out.println("Not a prime");
                }else{
                    System.out.println(i);
                    System.out.println(j);
                }

            }
        }
        
    }
    
    
}
