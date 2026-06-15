class Animal {
    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog Barking");
    }

    @Override
    void sound() {
        System.out.println("Dog Sound");
    }
}

public class TypeCasting {
    public static void main(String[] args) {

        Animal animal = new Dog(); // Upcasting
        animal.sound();
        //animal.bark(); //! Compile-time error: cannot find symbol

        Dog dog = (Dog) animal; // Downcasting
        dog.sound();
    }
}