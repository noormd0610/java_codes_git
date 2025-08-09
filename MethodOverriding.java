public class MethodOverriding {

    public static void main(String[] args) {
        Deer d1 = new Deer();
        d1.eat();
    }
}

class Animal {

    void eat() {
        System.out.println("animal is eating ");
    }
    
}

class Deer extends Animal {

    void eat() {
        System.out.println("deer is eating the food");
    }

}
