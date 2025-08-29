import java.util.*;


public class Armsnum {
    public static void main(String[] args) {
        int num = 153;
        int sum =0;
        int temp = num;
        while(temp!=0){
           int  rem = temp%10;
           sum = sum+ (rem*rem*rem);
           temp= temp/10;
        }
        if(sum==num){
            System.out.printf("its armstrong", num);
        }else{
            System.out.printf("Not an armstrong",num);
        }
    }
    
}
