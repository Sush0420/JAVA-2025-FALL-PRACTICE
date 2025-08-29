import java.util.*;

public class MaxNumArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[3];
        for(int i=0;i<3;i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0;i<3;i++){
             System.out.println(arr[i]);
        }
    int result= maxArray(arr);
    System.out.println("the max is"+ result);

    }
    
    static int maxArray(int[] arr){
        int max =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max)
            max = arr[i];
        }
          return max;
    }
}
