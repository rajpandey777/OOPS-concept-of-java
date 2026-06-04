interface Parent1{
    void Father();
}
interface Parent2{
    void Mother();
}
class Child implements Parent1, Parent2{
   public void Father(){
        System.out.println("This is a father");
    }
   public void Mother(){
        System.out.println("This is a mother");
    }
}



public class Inheritance7 {
    public static void main(String[] args){

        Child c =new Child();
        c.Father();
        c.Mother();
    }
}
