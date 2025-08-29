import java.util.*;


public class discountCalc {
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         System.out.println("Enter original price:");
         double original = sc.nextDouble();
         System.out.println("Enter the discount %:");
         double discount =sc.nextDouble();
         double result = discntCalc(original,discount);
         System.out.println("The total discount is:" +result);

    }
    static double discntCalc(double a, double b){
         double result =0;
         b = b/100.0 *a;
         result = a-b;
return result;
    }
}
