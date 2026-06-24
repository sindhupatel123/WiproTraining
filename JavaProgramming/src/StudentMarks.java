import java.util.Scanner;

public class StudentMarks{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of the subject of the student: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();
        int m6 = sc.nextInt();
        int total = m1+m2+m3+m4+m5+m6;
        double avg= total/6;
        System.out.println("The total marks: "+total);
        System.out.println("Average: "+avg);
        if (m1<35 || m2<35 || m3<35 || m4<35 || m5<35 || m6<35) {
            System.out.println("The student is failed");

        } else if (avg>70) {
            System.out.println("distinction");


        }else if(avg>60 && avg<=70){
            System.out.println("first class");

        }else if(avg>50 && avg<60){
            System.out.println("second class");

        }else{
            System.out.println("passed");
        }
           
        

sc.close();
}
}

