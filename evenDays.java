import java.util.*;


public class evenDays {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("How many days does Aug has?");
        int days =sc.nextInt();
        int count=0;
        for(int i=1;i<=days;i++){
            if(i%2==0){
             count ++;
            }
        }System.out.println("Kunal has gone " +count+"even days ");
    }
}
