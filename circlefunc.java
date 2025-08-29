import java.util.*;



public class circlefunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius: ");
        double radius = sc.nextDouble();
        System.out.println("The circumference is " + circumCirlce(radius));
       System.out.println("The area of the circle is: " + areaCircle(radius));


    }
    static double circumCirlce(double a){
      double area = 2*Math.PI*a;
        return area;

    }

    static double areaCircle( double a){
        double area  = Math.PI*a*a;
        return area;
    }
    
}
