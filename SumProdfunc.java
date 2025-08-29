import java.util.*;


public class SumProdfunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int num1= sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("The sum of two numbers are: " + sum(num1,num2));
        System.out.println("The product of two numbers are: " + product(num1, num2));
    }
    static int sum(int a, int b){
        int sum=0;
        sum = a+b;
        return sum;
    }
    static int product(int a, int b){
        int product =1;
        product = a*b;
        return product;
    }



}
