abstract class Employee {
    protected String name;
    protected int employeeID;

    public Employee(String name, int employeeID) {
        this.name = name;
        this.employeeID = employeeID;
    }

    public abstract double calcSalary();

    public void displayInfo() {
        System.out.println("Employee name: " + name);
        System.out.println("Employee ID: " + employeeID);
    }

}

class FullTimeEmployee extends Employee {
    private String type = "Full Time Employee";
    private double monthlySalary;

    FullTimeEmployee(String name, int employeeID, double monthlySalary) {
        super(name, employeeID);
        this.monthlySalary = monthlySalary;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + this.type);
        System.out.println("Salary: " + monthlySalary);
    }

    @Override
    public double calcSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private String type = "Part Time Employee";
    private int hoursWorked;
    private double hourlyWage;

    PartTimeEmployee(String name, int employeeID, int hoursWorked, double hourlyWage) {
        super(name, employeeID);
        this.hoursWorked = hoursWorked;
        this.hourlyWage = hourlyWage;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + this.type);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Wage: " + hourlyWage);
        System.out.println("Salary: " + hoursWorked * hourlyWage);
    }

    @Override
    public double calcSalary() {
        return hoursWorked * hourlyWage;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("Usman", 101, 75000.75);
        Employee emp2 = new PartTimeEmployee("Shazaib", 102, 8, 2000);

        System.out.println("----------------------");
        printEmployeeDetails(emp1);
        System.out.println("----------------------");
        printEmployeeDetails(emp2);
        System.out.println("----------------------");
    }

    public static void printEmployeeDetails(Employee emp) {
        System.out.println(emp.name + "\'s Details: ");
        emp.displayInfo();
    }
}
