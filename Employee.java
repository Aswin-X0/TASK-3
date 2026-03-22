class Employee implements Tax{
    private int Empid;
    private String name;
    private double salary;   


public Employee(int Empid, String name , double salary){
    this.Empid = Empid;
    this.name = name;
    this.salary = salary;
}

@Override
public double Taxcalculation() {
    return salary * Incometax;  
}

public void display(){
    System.out.println("Employee id ="  + Empid);
    System.out.println("Employee Name =" + name);
    System.out.println("Employee Salary =" + salary);
    System.out.println("Tax =" +Taxcalculation());

}
}
