import java.util.*;
import java.text.NumberFormat;


public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of units consumed:");
        int unitsconsumed = sc.nextInt();
        int rate = 5;
        int fixedcharge = 100;
        Locale france = new Locale.Builder()
                            .setLanguage("en")
                            .setRegion("FR")
                            .build();
        NumberFormat formatter = NumberFormat.getCurrencyInstance(france);
        int EB = unitsconsumed*rate + fixedcharge;
        System.out.println("Your Electricbill is:" + formatter.format(EB));
    }
    
}
