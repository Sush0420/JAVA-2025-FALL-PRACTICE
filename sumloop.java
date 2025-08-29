import java.util.*;

public class sumloop {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int sum =0;
     while(true){
        System.out.println("Enter a number or press x to stop");
        String s=sc.next();
        if(s.equals("x")){
          break;
        }
        try{
            int number =Integer.parseInt(s);
            sum +=number;

        }catch(NumberFormatException e){
            System.out.println("invalid input, press x to stop");

        }
        
     }
System.out.println(sum);









             }
}
