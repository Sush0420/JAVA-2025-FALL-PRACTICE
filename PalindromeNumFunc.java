import java.util.*;

public class PalindromeNumFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        System.out.println("is it palindrome t/f: " + isPalindrome(num));
        sc.close();
    }

    static boolean isPalindrome(int a) {
        if (a < 0) return false;        // negatives aren't palindromes

        int original = a;
        long rev = 0;                   // long to avoid overflow when reversing

        while (a != 0) {
            rev = rev * 10 + (a % 10);  // take last digit and build reverse
            a /= 10;                    // drop last digit
        }
        return rev == original;
    }
}
