class GrandFather{
    void Gp(){
        System.out.println("this is my grandfather");
    }
  }
  class Father extends GrandFather{
    void Fh(){
        System.out.println("this is my father");
    }
  }
  class Son extends Father{
    void Sn(){
        System.out.println("This is me" );
    }
  }
  
  public class Inheritance4 {
    public static void main(String[] args){
     Son s =new Son();
     s.Gp();
     s.Fh();
     s.Sn();
    }
}
