// Constructor is a special type of method which is used to initialize the object. It is called when an object of a class is created. It can be used to set initial values for object attributes.
class A{
   void add(){
    int a=1,b=2;
    System.out.println(a+b);

   }
   public static void main(String[] args) {
    A Obj = new A ();
    Obj.add();
   }
}


// default constructor
class add{
    add(){

    }
}

// parametrized constructor
class add1{
    int a,b;
    add1(int a, int b){
    }
}