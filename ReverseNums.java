import java.util.*;

public class ReverseNums {
    public static void main(String[] args) {
        int nums = 329938;
        int ans =0;
        
        while(nums>0){
            int rem = nums%10;
            nums /=10;
            ans= ans*10+rem;
        }System.out.println(ans);
    }


}
