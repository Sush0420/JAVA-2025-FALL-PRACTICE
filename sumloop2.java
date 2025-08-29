import java.util.*;


public class sumloop2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter any number to continue or enter 0 to stop:");
        int max =Integer.MIN_VALUE;
        int num ;
        while(true){
            num=sc.nextInt();
           
        if(num>max)   {
            max =num;
        }

            if(num==0){
                System.out.println("Invalid number/Stopped!");
                break;
            }
        }   
        if(max == Integer.MIN_VALUE){
            System.out.println("Invalid");
        }else{
            System.out.println("The maximum number is:"+max);
        }
            
        }
         
    }
    

