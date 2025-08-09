
public class CopyConstructor {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "NOORMD";
        s1.roll = 89;
        s1.pass = "ABCD";
        s1.marks[0] = 89;
        s1.marks[1] = 99;
        s1.marks[2] = 79;

        Student s2 = new Student(s1);
        s2.pass = "xyz";

        s1.marks[2] = 100;

        for (int i = 0; i < 3; i++) {
            System.out.println(s1.marks[i]);
        }

        for (int i = 0; i < 3; i++) {
            System.out.print(s2.marks[i] + "  ");
        }
    }
}

class Student {

    String name;
    int roll;
    String pass;
    int marks[];

    Student() {
        marks = new int[3];
        System.out.println("no-args constructor");
    }

    //shallow copy(refernce)
    // Student(Student s1) {
    //     //marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;                           
    //     this.marks=s1.marks;                                
    // }
 
    //deep copy(assign values into new array)
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;

        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = s1.marks[i];                
        }
    }
}
