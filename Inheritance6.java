class Animal{
    void Pt(){
        System.out.println(" All animal is eating water ");
    }
}
class Dog extends Animal{
    void Ch1(){
        System.out.println("Dog is Barking");
    }
}
class Cat extends Animal{
    void Ch2(){
        System.out.println("Cat is meowing");
    }
}


public class Inheritance6 {
    public static void main(String[] args){
      Dog c1 =new Dog();
      c1.Pt();
      c1.Ch1();

      Cat c2 =new Cat();
      c2.Pt();
      c2.Ch2();
    }
}
