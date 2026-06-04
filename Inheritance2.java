  class Animal{
    void Eat(){
        System.out.println("All animals are eat");
    }
  }
  class Dog extends Animal{
    void Bark(){
        System.out.println("Dog is Bark");
    }
  }
  
  public class Inheritance2 {
    public static void main(String[] args){
     Dog d =new Dog();
     d.Eat();
     d.Bark();
    }
}
