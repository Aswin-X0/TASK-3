import java.util.Scanner;

public class DriverMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee id");
        int Empid = sc.nextInt();

        System.out.println("Enter employee name");
        String name = sc.next();

        System.out.println("Enter Yearly Salary");
        double salary = sc.nextDouble();
         
        System.out.println("\nEnter Product ID:");
        int Productid = sc.nextInt();

        System.out.println("Enter Product Price:");
        double Price = sc.nextDouble();

        System.out.println("Enter Quantity:");
        double Quantity = sc.nextDouble();

        Employee emp = new Employee(Empid, name, salary);
        Product product = new Product(Productid, Price, Quantity);



        System.out.println("- Employee Details -");
        emp.display();

        System.out.println("- Product Details -");
        product.display();

        sc.close();


    }

     
}