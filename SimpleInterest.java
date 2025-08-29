import java.util.*;


public class SimpleInterest {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the principle");
    int principle = sc.nextInt();
    int rate = 10;
    int time = 20;
    int p= principle;
    int r = rate;
    int t = time;
    int SI = p*r*t/100;
    System.out.println("The simple interest is:" +SI);
  }


    
}
