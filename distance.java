import java.util.*;



public class distance {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
         System.out.println("Enter point A: ");
    double a1 = sc.nextDouble();
        double b1 = sc.nextDouble();
        System.out.println("Enter point B :");
         double a2= sc.nextDouble();
        double b2=sc.nextDouble();
        double result = distCalc(a1,a2,b1,b2);
        System.out.println("The distance of point A and B is:" +result);
        
    }
    static double distCalc ( double a1, double a2, double b1, double b2){
        double distance = Math.sqrt(Math.pow(a2-a1,2)+Math.pow(b2-b1,2));
        return distance;
    }
    
}
