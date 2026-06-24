import java.util.Scanner;

public class ClassCalc {
    void add (int a, int b) {
        int add= a + b;
        System.out.println("Addition: "+add);
    }
    void sub (int a, int b){
        int sub = a - b;
        System.out.println("subtraction: "+sub);

    }
    void mul (int a, int b){
        int mul = a * b;
        System.out.println("multiplication: "+mul);
    }
    void div(int a, int b){
        int div = a / b;
        System.out.println("division: "+div);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int a = sc.nextInt();
        System.out.println("Enter the second number");
        int b = sc.nextInt();
        ClassCalc o = new ClassCalc();
        o.add(a,b);
        o.sub(a,b);
        o.mul(a,b);
        o.div(a,b);
        sc.close();

        }
    }
