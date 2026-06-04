public class Class5 {
    String model;
     
    Class5(String n){
        model =n;
    }
    void Bike(){
        System.out.println("This is a Yamaha bike ," + model);
    }
   public static void main(String[] args){
    Class5 c =new Class5("Yamaha");
      c.Bike();

   } 
}
