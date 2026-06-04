public class Class3 {
    String color ;

    void show(){
        System.out.println("The color of pen is:" + color);
    }

    public static void main(String[] args){
        Class3 c1 = new Class3();
        c1.color ="Navy Blue";

        Class3 c2 =new Class3();
        c2.color ="Black";

        c1.show();
        c2.show();
    }
}
