class Animal {
    public void eat() {
        System.out.println("Animal is eating.");
    }
    }
    class Dog extends Animal {
        public void bark() {
            System.out.println("Dog is barking.");
        }
            }
public class SingleInheritance {
    public static void main(String[] args) {
        // Create an instance of the subclass
        Dog dog = new Dog();        
        // Call methods from the superclass
        dog.eat();
        
        
        // Call method from the subclass
        dog.bark();
    }
    
}
