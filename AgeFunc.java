import java.util.*;



public class AgeFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age:");
        int age = sc.nextInt();
        System.out.println("Can this person vote T/F?" + ageCalc(age));

    }
    static boolean ageCalc(int a){
        if(a>=18){
            return true;
        }
        return false;
    }
    
}
