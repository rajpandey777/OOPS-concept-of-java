interface Vehicle{
    void type();
}
class Fourw implements Vehicle{
    public void type(){
        System.out.println("I am four wheeler");
    }
}
class Twow implements Vehicle{
    public void type(){
        System.out.println("I am two wheeler");
    }
}
class Hybridcar extends Fourw{
    public void hybridType(){
        System.out.println("I am hybrid car");
    }
}


public class Inheritance8 {
    public static void main(String[] args){


        Hybridcar car = new Hybridcar();
        car.type();
        car.hybridType();
    }
}
