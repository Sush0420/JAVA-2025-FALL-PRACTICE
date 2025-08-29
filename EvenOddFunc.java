import java.util.*;



public class EvenOddFunc {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int num = sc.nextInt();
        System.out.println("The given number even T/F? " +evenNum(num));
        System.out.println("The given number odd T/F? " +oddNum(num));
        

    }
    static boolean evenNum(int a){
        if(a%2 ==0){
               return true; 
        }
            return false;
        
    }

    static boolean oddNum(int b){
       if(b%2 !=0){
        return true;
       }

        return false;
    } 
    
}
