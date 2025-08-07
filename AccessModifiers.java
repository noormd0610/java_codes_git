 public class AccessModifiers {

    public static void main(String[] args) {
        // Creating an object of Bank
        Bank b1 = new Bank();

        // Accessing public variable directly
        b1.userName = "noor";
        System.out.println(b1.userName);

        // Accessing private variable indirectly using public method
        b1.setPass("abc"); //  Allowed because setPass() is public
      
    }
}

 
class Bank {

    // public variable - can be accessed directly
    public String userName;

    // private variable - only accessible inside this class
    private String password;

    // public method to set private variable
    public void setPass(String pwd) {
        password = pwd; // ✅ Allowed - accessing private variable within the same class
    }
}
