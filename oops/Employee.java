
/*
Employee Management System
Concepts: Class, Constructor, Inheritance, Encapsulation
Problem:
Create a class Employee with fields: name,
 id, and salary.
Create a subclass Manager that adds a department.
Write methods to input and display employee/manager details.

 */
import java.util.Scanner;

public class Employee {
    String  name;
    int id;
    double  salary;

    public void inputDetails() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        this.name = s.nextLine();
        System.out.print("Enter Employee ID: ");
        this.id = s.nextInt();
        System.out.print("Enter Employee Salary: ");
        this.salary = s.nextDouble();
        s.nextLine();
    }
    public void displayDetails() {
        System.out.println("Employee Name: " + this.name);
        System.out.println("Employee ID: " + this.id);
        System.out.println("Employee Salary: " + this.salary);
    }
}

class Manager extends Employee {
    String department;

    public void inputDetails() {
        super.inputDetails();
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Manager Department: ");
        this.department = s.nextLine();
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Manager Department: " + this.department);
    }

}
