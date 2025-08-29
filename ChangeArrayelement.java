import java.util.*;



public class ChangeArrayelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        for(int row=0; row < arr.length; row++){
            for(int col=0; col<arr[row].length; col ++){
                arr[row][col] = sc. nextInt();
            }
        }
        System.out.println("Array before change:");
        for(int row=0; row < arr.length; row++){
            for(int col=0; col<arr[row].length; col ++){
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println("Array after change:");
        changeArrayElement(arr, 1, 2);
        for(int row=0; row < arr.length; row++){
            for(int col=0; col<arr[row].length; col ++){
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }

    }

    static void changeArrayElement(int[][] arr, int a, int b){
        arr[1][2] = 7;
    }
    
}
