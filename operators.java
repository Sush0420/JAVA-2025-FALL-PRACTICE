import java.util.*;

public class operators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int num1 =5;
        System.out.println("The first number is:"+num1);
        int num2 =10;
        System.out.println("The first number is:"+num2);
        System.out.println("Enter the operator:");
        char ch =sc.next().charAt(0);
       
        
        if(ch =='+'){
            int ans =num1+num2;
             System.out.println(ans);
        }
        if(ch =='-'){
            int ans =num1-num2;
            System.out.println(ans);
        }
         if(ch =='*'){
            int ans =num1*num2;
            System.out.println(ans);

        }
        if(ch =='/'){
            int ans =num1/num2;
            
         System.out.println(ans);
            
        }
        if(ch =='%'){
            int ans =num1%num2;
             System.out.println(ans);
        }
        
    }
       
}

