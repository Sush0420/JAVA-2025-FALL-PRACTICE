import java.util.*;

public class StringPalindrome {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String name=sc.next();
    String reverse = "";
    for(int i=name.length()-1; i>=0;i--){
        reverse += name.charAt(i);
    }
    if(name.equals(reverse)){
        System.out.println("Palindrome");
        
    }else{
        System.out.println("Not Palindrome");
    }

}
    
}
