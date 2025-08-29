import java.util.*;

public class LcmHcfWithoutFunc {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the first number:");
        int num1= sc.nextInt();
        System.out.println("Enter the second number:");
        int num2= sc.nextInt();
        int a = num1;
        int b =num2;
        //to find hcf(euclidean algo)
        while(b!=0){
            int temp =b;
            b=a%b;
            a=temp;
        }
          int hcf =a;
          //to find lcm (lcm*hcf=num1*num2)
          int lcm = num1*num2/hcf;
          System.out.println("LCM is :"+lcm);
          System.out.println("HCF is:"+hcf);





    }
}
