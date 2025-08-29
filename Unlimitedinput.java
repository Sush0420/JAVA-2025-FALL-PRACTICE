import java.util.*;


public class Unlimitedinput {
    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int sum=0;
        while(true){
            System.out.println("Enter a number or enter x to stop:");
            String s  = sc.next();
            if(s.equals("x")){
                break;
            }
            try{
                int num =Integer.parseInt(s);
                 sum += num;

            }catch(NumberFormatException e){
                System.out.println("Invalid input, press X to stop:");

            }
           
            System.out.println("The sum of all inputs are: " + sum);

        }
    }
}
