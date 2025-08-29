import java.util.*;

/*Write a program to print the sum of negative numbers, sum of positive even 
numbers and the sum of positive odd numbers from a list of numbers (N) entered by the user. 
The list terminates when the user enters a zero.*/
public class NegPostivieNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        int sumNeg=0;
        int sumPosEven=0;
        int sumPosodd =0;
          System.out.println("Enter number or press 0 to stop:");
        while(true){
          int num=sc.nextInt();
           if(num==0){
            break;
           }
           if(num<0){
            sumNeg +=num;
             
           }
           else if(num%2==0){
            sumPosEven +=num;
            
           }
           else{
            sumPosodd += num;
             
           }
        } 
        System.out.println("The sum of negnum are:"+sumNeg);
        System.out.println("The sum of pos even are:"+sumPosEven);
        System.out.println("The sum of pos odd are:"+sumPosodd);
    }
    
}
