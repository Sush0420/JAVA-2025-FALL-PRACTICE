import java.util.*;


public class sumProductDiff {
public static void main(String[] args) {
    int n = 124;
    int sum = 0;
    int product = 1;
    int result=0;
    while(n>0){
        int digit = n%10;
        sum +=digit;
        product *= digit;
        result =product - sum;
    }System.out.println(result);
}
    
}
