
public class Oops {

    public static void main(String args[]) {
        Pen p1 = new Pen();   //object
        p1.setColor("orange");
        System.out.println(p1.color);
        p1.setTip(4);
        System.out.println(p1.tip);
    }
}

class Pen {  //class

    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }

}
