
public class Inheritance {

    public static void main(String[] args) {
        //single inherit
        // Fish f1 = new Fish();
        // f1.swim();

        //multi inherit
        // Lion L1 = new Lion();
        // L1.breadth();
        
        //hierarchial inherit
        Dog doggy = new Dog();
        doggy.barrk();
        doggy.eat();

        Bird pari = new Bird();
        pari.fly();
        pari.eat();

    }
}

//base/parent  class
class Animal {

    void eat() {
        System.out.println("eat");
    }

    void breadth() {
        System.out.println("breadth");
    }

    void skinColor() {
        System.out.println("skin color");
    }
}

//single inherit   base--->derived
//derived/child class
// class Fish extends Animal {
//     void swim() {
//         System.out.println("swim");
//     }
// }
// multi inherit    base--->derived-->derived
// //derived/child class
// class Mammels extends Animal {
//     void legs() {
//         System.out.println("legs");
//     }
// }
// //derived/child class
// class Lion extends Mammels {
//     void breed() {
//         System.out.println("LION BREED");
//     }
// }
//hierarchial inherit  
class Bird extends Animal {

    void fly() {
        System.out.println("fly");
    }
}

class Dog extends Animal {

    void barrk() {
        System.out.println("BARRKS BOWW BOWWWWW...");
    }
}
