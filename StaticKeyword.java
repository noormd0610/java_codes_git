
public class StaticKeyword {

    public static void main(String[] args) {

        Car c1 = new Car();
        c1.model = "fortuner";
        System.out.println(c1.model);

        Car c2 = new Car();
        System.out.println(c2.model);
        c2.model = "bmw";
        
        System.out.println(c2.model);
        System.out.println(c1.model);

    }
}

class Car {

    static String model;

}
