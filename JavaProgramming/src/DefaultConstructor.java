public class DefaultConstructor {
    DefaultConstructor(){
        System.out.println("This is a default constructor");
    }
    public static void main(String[] args) {
        DefaultConstructor obj = new DefaultConstructor();
        System.out.println("Object created: " + obj);
    }
    
}
