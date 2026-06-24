public class StudentDetails {
    // Constructor
    StudentDetails(String n, String b, int r) {
       
        System.out.println("Name : " + n);
        System.out.println("Branch : " + b);
        System.out.println("Roll No : " + r);
    }

    public static void main(String[] args) {
        new StudentDetails("virat", "ECE", 101);
        new StudentDetails("sachin", "EEE", 102);
        new StudentDetails("sindhuja", "CSE", 103);
    }
}

