public class MethodOverloading {
        void add(int a, int b) {
            System.out.println("Sum: " + (a + b));
        }
        void add(double a, double b) {
            System.out.println("Sum: " + (a + b));
        }
        void add(int a, int b, int c) {
            System.out.println("Sum: " + (a + b + c));
        }
        public static void main(String[] args) {
            MethodOverloading obj = new MethodOverloading();
            obj.add(5, 10); // Calls the first method
            obj.add(5.5, 10.5); // Calls the second method
            obj.add(1, 2, 3); // Calls the third method

        }
    }