
public class Constructor {

    public static void main(String[] args) {
        Student s1 = new Student("Mohammad");
        System.out.println(s1.name);
    }
}

class Student {

    String name;
    int roll;

    // Student(){
    //     System.out.println("constructor....");
    // }
    Student(String name) {
        this.name = name;
    }
}
