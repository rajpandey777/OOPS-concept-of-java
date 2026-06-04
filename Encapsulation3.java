class Employee{
    private double salary;

    public void setSalary(double s){
        if(s>0)
        salary =s;
    }
    public double getSalary(){
        return salary;
    }
}

public class Encapsulation3 {
    public static void main(String[] args){
        Employee e = new Employee();
        e.setSalary(25000);
        System.out.println("Salary " + e.getSalary());
    }
    
}
