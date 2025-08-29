public class Abstraction {
    public static void main(String [] args) {
    
        Dog dog = new Dog();
       
        dog.walk();
        dog.eat();
    }
}
abstract class  Animal {
void eat () {
    System.out.println("Eating...");
    }
    abstract void walk ();
}

class Dog extends Animal {
    void walk() {
        System.out.println("Walking....");
    }
}
