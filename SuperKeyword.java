
public class SuperKeyword {

    public static void main(String[] args) {
        Kid h = new Kid();
        // h.color = "red";
        System.out.println(h.color);
    }
}

class Teacher {

    String color;
 
    public Teacher() {
        System.out.println("teacher constructor");
    }

}

class Kid extends Teacher {

   

    Kid() {
        super.color = "red";
        System.out.println("kid constructor");
    }

}
