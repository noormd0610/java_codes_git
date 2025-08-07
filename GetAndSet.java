
public class GetAndSet {

    public static void main(String[] args) {
        Car C1 = new Car();
        C1.setColor("orange");
        System.out.println(C1.getColor());
    }
}

class Car {

    public String Model;
    private String color;
    private int price;

    void setColor(String color) {
        this.color = color;
    }

    String getColor() {
        return this.color;
    }

}
