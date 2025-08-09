
public class MethodOverloading {

    public static void main(String[] args) {
        calculator cal = new calculator();
        cal.sum(2, 3.4);
    }

}

class calculator {

    void sum(int a, int b) {
        System.out.println(a + b);
    }

    void sum(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    void sum(double a, double b) {
        System.out.println(a + b);
    }

    void sum(double a, double b, double c) {
        System.out.println(a + b + c);
    }

}
