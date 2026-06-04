class Student{
    private String name;
    public void setName(String newn){
        name = newn;
    }
    public String getName(){
        return name;
    }
}

public class Encapsulation2 {
    public static void main(String[] args){
        Student s = new Student();
        s.setName("Rishuraj");
        System.out.println("Name " + s.getName() );
    }
}
