class Parent{
    void Pt(){
        System.out.println("This is a parent class");
    }
}
class Child1 extends Parent{
    void Ch1(){
        System.out.println("This is a Child1 Class");
    }
}
class Child2 extends Parent{
    void Ch2(){
        System.out.println("This is a Child2 Class");
    }
}


public class Inheritance5 {
    public static void main(String[] args){
      Child1 c1= new Child1();
      c1.Pt();
      c1.Ch1();

      Child2 c2 =new Child2();
      c2.Pt();
      c2.Ch2();
    }
}
