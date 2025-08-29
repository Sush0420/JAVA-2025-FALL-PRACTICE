import java.util.*;


public class varargs {
    public static void main(String[] args) {
  fun(1,3,"Sush","Anu");
       
        
    }
    static void fun(int a, int b, String...v){
        System.out.print(a +" "+b+" "+Arrays.toString(v));
          

    }
}
