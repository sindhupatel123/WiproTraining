// program to find biggest of two numbers
import java.util.Scanner;
public class BiggestNum {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n1 = sc.nextInt();
        System.out.println("Enter number: ");
        int n2 = sc.nextInt();
        if(n1 > n2){
            System.out.println("n1 is big");
        }
        else{
            System.out.println("n2 is big");
        }
sc.close();

    }
    
}
