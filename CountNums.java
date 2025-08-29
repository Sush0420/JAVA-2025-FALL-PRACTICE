import java.util.*;


public class CountNums {
    public static void main(String[] args) {
        Scanner sc=  new Scanner(System.in);
        int nums=sc.nextInt();
         
        int count =0;
        while(nums>0){
            int remainder = nums%10;  // to get last digit of nums
            if(remainder==2){
             count ++;
            }
            nums /=10;
        }System.out.println(count);
    }
}
 