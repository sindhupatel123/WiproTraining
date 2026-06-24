import java.util.Scanner;
// program to find area of rectangle
public class AreaOfrectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("enter the length: ");
        int length = sc.nextInt();
        System.err.println("enter the breadth: ");
        int breadth = sc.nextInt();
        int area = length * breadth;
        System.out.println("the area of the rectangle is: " + area);
        sc.close();
    }
    
}
