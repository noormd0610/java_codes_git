 public class AccessModifiers {

    public static void main(String[] args) {
        Bank b1 = new Bank();
        b1.userName = "noor";
        System.out.println(b1.userName);
      System.out.println(b1.setPass("abc"));
    
    }
}

class Bank {
    public String userName;
    private String password;
    public String setPass(String pwd) {
        password = pwd;  
        return password;
    }
}
