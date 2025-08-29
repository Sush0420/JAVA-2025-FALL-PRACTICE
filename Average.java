import java.util.*;


public class Average {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int count = 5;  // total numbers

        System.out.println("Enter 5 numbers:");

        for (int i = 1; i <= count; i++) {
            int num = sc.nextInt();
            sum += num;
        }

        double average = (double) sum / count;

        System.out.println("Average = " + average);
    
}
}