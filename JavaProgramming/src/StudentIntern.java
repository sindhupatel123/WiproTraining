class Student{
    int htno;
    String name;
    int salary;
    void setHtno(int no) {
    htno = no;}
void setName(String n){
    name = n;
}
void setSalary(int s){
    salary = s;
}
void getStudentDetails(){
    System.out.println(name + " salary is"+ salary);
}
}
public class StudentIntern {
    public static void main(String[] args) {
        Student st = new Student();
        st.setHtno(67);
        st.setName("sindhu");
        st.setSalary(45678);
        st.getStudentDetails();
        
    }
    
}
