class Animal {                         // parent
    void eat() { System.out.println("Animal eats"); }
}
class Dog extends Animal {             // single:       Animal -> Dog
    void bark() { System.out.println("Dog barks"); }
}
class Puppy extends Dog {              // multilevel:   Animal -> Dog -> Puppy
    void weep() { System.out.println("Puppy weeps"); }
}
class Cat extends Animal {             // hierarchical: Animal -> Dog, Cat
    void meow() { System.out.println("Cat meows"); }
}
public class InheritDemo {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat(); p.bark(); p.weep();
        new Cat().meow();
    }
}
