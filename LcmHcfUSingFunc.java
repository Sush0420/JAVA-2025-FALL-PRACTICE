import java.util.*;


public class LcmHcfUSingFunc {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number:");
    int num1 = sc.nextInt();
    System.out.println("Enter second number:");
    int num2= sc.nextInt();
    int hcf= hcf(num1,num2);
    int lcm = num1*num2/hcf;

    System.out.println("The HCF is:"+hcf); 
     System.out.println("The LCM is:"+lcm);   

  }  
  public static int hcf(int a, int b){
    if(b==0)
        return a;
    else
        return hcf(b,a%b);
    
  }


}
