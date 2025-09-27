/*Description: Build an employee management system with the following requirements:
Use an abstract class Employee with fields like employeeId, name, and baseSalary.
Provide an abstract method calculateSalary() and a concrete method displayDetails().
Create two subclasses: FullTimeEmployee and PartTimeEmployee, implementing calculateSalary() based on work hours or fixed salary.
Use encapsulation to restrict direct access to fields and provide getter and setter methods.
Create an interface Department with methods like assignDepartment() and getDepartmentDetails().
Ensure polymorphism by processing a list of employees and displaying their details using the Employee reference.
 */

abstract class Employee{
     int employeeId;
    private int baseSalary;
     String name;

    Employee(int employeeId,String name,int baseSalary){
        this.employeeId=employeeId;
        this.baseSalary=baseSalary;
        this.name=name;
    }
    int getSalary(){
        return baseSalary;
    }
    void setSalary(int baseSalary){
        this.baseSalary=baseSalary;
    }
    
    abstract void calculateSalary();
    public void displayDetails(){
        System.out.println("Employee Id is: "+employeeId);
        System.out.println("Employee Name is: "+name);
        System.out.println("Base Salary of the Employee is: "+baseSalary);
    }
}

class FullTimeEmployee extends Employee implements Department{
    int tenure=25,fixedSalary; 
    String department;
    FullTimeEmployee(int employeeId,String name,int baseSalary){
        super(employeeId, name, baseSalary);
        fixedSalary=baseSalary;
        System.out.println("Employee Id is: "+employeeId);
        System.out.println("Employee Name is: "+name);
    }
    void calculateSalary(){
         if(tenure>=25){
            fixedSalary+=2000;
            System.out.println("Salary of the Full time Employee is: "+fixedSalary);
         }
    }

    public void assignDepartment(String department){
        this.department=department;
    }

    public String getDepartmentDetails(){
        return department;
    }
}

class PartTimeEmployee extends Employee implements Department{
    int hours,payRate,salary;
    String department;
    PartTimeEmployee(int employeeId,String name,int baseSalary,int hours, int payRate){
        super(employeeId, name, baseSalary);
        this.hours=hours;
        this.payRate=payRate;
        System.out.println("Employee Id is: "+employeeId);
        System.out.println("Employee Name is: "+name);
    }
    void calculateSalary(){
       salary=hours*payRate;
       System.out.println("Working hours and Pay Rate of the part time employee are:  "+hours+" , "+payRate+" and the fixed Salary is: "+salary);
    }

    public void assignDepartment(String department){
        this.department=department;
    }

    public String getDepartmentDetails(){
        return department;
    }
}

interface Department{
    public void   assignDepartment(String department);
    public String getDepartmentDetails();
    
}

public class Employees{
 public static void main(String[] args) {
    Employee emp1=new FullTimeEmployee(101, "Malika", 50000);
    emp1.calculateSalary();
    ((Department)emp1).assignDepartment("Mathematics");
    String empDepartment1=((Department)emp1).getDepartmentDetails();
    System.out.println("The Department of the Employee is:  "+empDepartment1);
    Employee emp2=new PartTimeEmployee(102, "Runal", 50000, 40, 3000);   
    emp2.calculateSalary();
    ((Department)emp2).assignDepartment("Programming");
    String empDepartment2=((Department)emp2).getDepartmentDetails();
    System.out.println("The Department of the Employee is:  "+empDepartment2);    

 }
}