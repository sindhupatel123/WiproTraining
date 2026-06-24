import java.util.Scanner;

public class Variabletest { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);
        if ((c > 'A' && c < 'Z') || (c > 'a' && c < 'z')) {
            System.out.println("Alphabet");
    }else if(c > 0 && c < 0)
{
    System.out.println("digit");
}else{
    System.out.println("special character");
}

 sc.close();       
       
    } 
}
