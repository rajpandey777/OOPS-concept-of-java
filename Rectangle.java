 // Class 7.java
 
 public class Rectangle{
    int length,width;

    Rectangle(){
        length = 5;
        width =3;
    }
    Rectangle(int l, int w){
        length =l;
        width =w;
    }
    void area(){
        System.out.println("Area: " + (length* width));
    }
    public static void main(String[] args){
      Rectangle r1 =new Rectangle();
      Rectangle r2 =new Rectangle(10,4);

      r1.area();
      r2.area();
    }
 }