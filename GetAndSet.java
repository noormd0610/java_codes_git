 public class GetAndSet{
    public static void main(String[] args) {
        TeddyBear t1=new TeddyBear();
        t1.setSecret("don");
        System.out.println(t1.getSecret());
    }
 }

 class TeddyBear{
    public String fabric;
    public int price;
    private String secret;

    public String getSecret(){
        return this.secret;
    }

    public void setSecret(String secret){
        this.secret=secret;
    }

 }