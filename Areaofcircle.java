import java.util.* ;
    

public class Areaofcircle {
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    char choice;
  do{
    System.out.println("Enter the radius of the circle:");
    double radius = sc.nextDouble();
    
    double area = Math.PI*radius*radius;
    System.out.printf("Area of the circle is:"+area);

    System.out.println("Do you want to continue y/n");
    choice = sc.next().charAt(0);


  }while(choice=='y' || choice == 'Y');
System.out.println("Thank you!");









    
}
    
}
