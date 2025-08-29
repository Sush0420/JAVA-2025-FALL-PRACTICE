import java.util.*;

public class Tan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
while (true) {
    System.out.print("Enter x (radians) or 'x' to exit: ");
    String input = sc.nextLine();
    if (input.equalsIgnoreCase("x")) break;

    try {
        double x = Double.parseDouble(input);
        if (Math.abs(Math.cos(x)) < 1e-6)

            System.out.println("tan(x) is undefined at x = " + x);
        else
            System.out.printf("tan(%.6f) = %.6f\n", x, Math.tan(x));
    } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number.");
    }
}

    }
    
}
