import java.util.*;


public class MaxMinFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
       
        int num1 =maxNum(a,b,c);
         System.out.println("The maximum is: " +num1);
        
        int num2 = minNum(a, b, c);
        System.out.println("The minimum is:"+ num2);
        }

 static int  maxNum(int a, int b, int c){
    int max=0;
    if(a>b){
        max= a;
    }
        else if(b>c){
            max =b;
        }
        else{
            max = c;
        } return max;

    }

    static int minNum(int a, int b, int c){
        int min=0;
        if(a<b){
            min= a;
        }
        else if(b<c){
            min=b;
        }
        else{
            min=c;
        } 
        return min;
    }
 }
















  

