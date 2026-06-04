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
  class Puppy extends Dog{
    void Weep(){
        System.out.println("Puppy is weeping" );
    }
  }
  
  public class Inheritance3 {
    public static void main(String[] args){
     Puppy p =new Puppy();
     p.Eat();
     p.Bark();
     p.Weep();
    }
}
