import java.util.*;


public class Marks {
    public static void main(String[] args) {
        Scanner sc=  new Scanner(System.in);
        System.out.println("Enter the marks: ");
        int marks = sc.nextInt();
        System.out.println("you have secured " +gradeCalc(marks) + "in your subject");

    }
    static int gradeCalc(int a){
        if(a>=91 || a<=100)
        System.out.println("AA");
        else if(a>=71 || a<=80)
        System.out.println("AB");
       else if(a>= 61 || a<=70)
        System.out.println("BB");
        else if(a>=51 || a<=60)
        System.out.println("BC");
        else if(a>=41 || a<=50)
        System.out.println("CD");
         else if(a>=51 || a<=60)
        System.out.println("BC");
        else
        System.out.println("Fail");
        return a;

    }
    
}
