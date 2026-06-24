import java.util.Scanner;
public class CountOfWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        String[] words = str.split("\\s+");
        int count = words.length;

                System.out.println(count);
        sc.close();
    }
    
}
