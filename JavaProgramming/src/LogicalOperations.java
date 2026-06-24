// program to perform logical operators
import java.util.Scanner;

public class LogicalOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a==b && a>b);
        System.out.println(a==b || a<b);
        System.out.println(!(a==b));
        sc.close();
        
    }
    
}
