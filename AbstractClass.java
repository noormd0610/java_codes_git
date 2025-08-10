
public class AbstractClass {

    public static void main(String[] args) {
        Labrador L = new Labrador();
        //Animal-->Dog-->Labrador 
//output=
// Animal Constructor Called
// Dog Constructor Called
// Labrador Constructor Called
    }
}

abstract class Animal {

    //constuctor
    Animal() {

        System.out.println("Animal Constructor Called");
    }

    //non-abstract method
    void eat() {
        System.out.println("eat");
    }

    //abstract method
    abstract void walk();

}

class Dog extends Animal {

    Dog() {
        System.out.println("Dog Constructor Called");

    }

    void walk() {
        System.out.println("walking doggy ...");
    }

}

class Labrador extends Dog {

    Labrador() {
        System.out.println("Labrador Constructor Called");
    }

}
