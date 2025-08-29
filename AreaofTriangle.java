import java.util.* ;

public class AreaofTriangle {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char choice;
    do{
    System.out.println("Enter the base of triangle");
    double base = sc.nextDouble();
    System.out.println("Enter the height of triangle");
    double height = sc.nextDouble();

    double area = 0.5*base*height;
    System.out.println("Area of triamgle is:"+area);

    System.out.println("Do you want to continue (y/n)");
    choice = sc.next().charAt(0);


}while(choice =='y'|| choice =='Y');
System.out.println("Thank you");
    
}
}
