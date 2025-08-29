import java.util.*;


public class printArms {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a number");
    int nums = sc.nextInt();
       int ans = armsNum(nums);
       System.out.println(ans);
    }
    static int armsNum(int n){
        int sum=0;
        while(n !=0){
            int rem=n%10;
            sum =sum+(rem*rem*rem);
            n /=10;

        }
        return sum;
    }
    
}
