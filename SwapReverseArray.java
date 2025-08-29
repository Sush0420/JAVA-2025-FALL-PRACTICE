import java.util.*;


public class SwapReverseArray {
    
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int[][] arr = new int[3][3];
    for(int row=0;row<arr.length;row++){
        for(int col=0; col<arr[row].length; col++){
            arr[row][col]=sc.nextInt();
        }
    }
System.out.println("Before Swapping:");
 for(int row=0;row<arr.length;row++){
        for(int col=0; col<arr[row].length; col++){
            System.out.print(arr[row][col]+ " ");
        }
        System.out.println();
    }

swap(arr, 1,2, 1,2);
System.out.println("After Swapping");

  for(int row=0;row<arr.length;row++){
        for(int col=0; col<arr[row].length; col++){
            System.out.print(arr[row][col]+ " ");
        }
        System.out.println();
    }


}

static void swap(int[][] arr, int row1, int row2, int col1, int col2){  //swapped by elements here.  check gpt for swapping row and swapping col separately
    int temp= arr[row1][col1];
    arr[row1][col1]=arr[row2][col2];
    arr[row2][col2]= temp;
}
 

}
