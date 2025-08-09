
public class HybridInherit {

    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.barrk();
        d1.eat();
    }
}

class Animal {

    void eat() {
        System.out.println("eat");
    }
}

class Mammal extends Animal {

    void walk() {
        System.out.println("mammal walk");
    }
}

class Dog extends Mammal {

    void barrk() {
        System.out.println("doggy bark");
    }
}

class Cat extends Mammal {

    void memo() {
        System.out.println("meowwwwww");
    }
}

class Human extends Mammal {

    void HumanDanger() {
        System.out.println("HumanDanger Human");
    }
}

class Bird extends Animal {

    void fly() {
        System.out.println("fly");
    }
}

class Peacock extends Bird {

    void nationalBird() {
        System.out.println("nationalBird peacock");
    }
}

class Fish extends Animal {

    void swim() {
        System.out.println("swim");
    }
}

class Tuna extends Fish {

    void sleep() {
        System.out.println("sleep");
    }
}

class Shark extends Fish {

    void bigMouth() {
        System.out.println("Shark bigMouth ");
    }
}
