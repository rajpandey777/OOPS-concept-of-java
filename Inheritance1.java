class Parent{
    void display(){
        System.out.println("This is a Parent class");
    }
}
class Child extends Parent{
    void show(){
        System.out.println("This is a Child class");
    }
}

public class Inheritance1 {
    public static void main(String[] args){
     Child obj =new Child();
     obj.display();
     obj.show();
    }
}
