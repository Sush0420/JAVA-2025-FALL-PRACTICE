import java.text.NumberFormat;
import java.util.Locale;
import java.util.*;


public class CurrencyFormat {
    public static void main(String[] args) {
       /*  int amount=1000;
        NumberFormat inr = NumberFormat.getCurrencyInstance(new Locale("en","IN"));
        System.out.println("INR :"+inr.format(amount));

        NumberFormat usd = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println("USD :"+usd.format(amount));*/
      double amntinr =100;
      double exchangerate = 62;
      double amntusd = amntinr*exchangerate;
      System.out.printf("₹%.2f =$%.2f",amntinr, amntusd);
        
    }
    
}
