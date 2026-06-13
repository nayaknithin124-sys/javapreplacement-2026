
import java.util.Scanner;

public class day1 {
    public static void main(String[] args) {
        var a=10;
       var b=40;
       var c=50;

        Scanner sc=new Scanner(System.in);
        
        System.out.println((a>b)&&(a>c)? "A greater" :(b>c) ? "B greater" : "C greater");

    }
    
}
