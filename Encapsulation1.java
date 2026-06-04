class Person{
    private int age ;

    public void setAge(int age){
        if(age>0){
            this.age =age;
        }
    }
    public int getAge(){
            return age;
    }
}

public class Encapsulation1 {
    public static void main(String[] args){
        Person p = new Person();
        p.setAge(18);
        System.out.println("Age " + p.getAge());
    }
    
}
