import java.time.LocalDate;
import java.time.Period;

public class Employee {

    private String name;
    private double salary;
    private LocalDate hireDate;

    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public int getYearsOfService() {
        LocalDate today = LocalDate.now();
        return Period.between(hireDate, today).getYears();
    }

    public void displayInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: $" + salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + getYearsOfService());
    }

    public static void main(String[] args) {
        Employee emp = new Employee("John Doe", 55000, LocalDate.of(2020, 5, 1));
        emp.displayInfo();
    }
}
