import java.util.Scanner;

class Employee {
    private final int id;      
    private String name;
    private String department;
    private double salary;
    private String joiningDate;

    static int totalEmployees = 0;

    Employee(int id, String name, String department,
             double salary, String joiningDate) {

        if (name.isEmpty() || salary <= 0) {
            System.out.println("Invalid Employee Data");
            System.exit(0);
        }

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.joiningDate = joiningDate;

        totalEmployees++;
    }

    public int getId() {
        return id;
    }

    public void updateSalary(double newSalary, boolean managerApproval) {

        double increasePercent =
                ((newSalary - salary) / salary) * 100;

        if (increasePercent <= 20 || managerApproval) {
            salary = newSalary;
            System.out.println("Salary Updated");
        } else {
            System.out.println("Manager Approval Required");
        }
    }

    public void generateReport() {
        System.out.println("\nEmployee Report");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("Joining Date: " + joiningDate);
    }
}

public class HRPortal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Joining Date: ");
        String date = sc.nextLine();

        Employee emp = new Employee(id, name, dept, salary, date);

        emp.generateReport();

        System.out.println("\nTotal Employees: "
                + Employee.totalEmployees);

        System.out.print("\nEnter New Salary: ");
        double newSalary = sc.nextDouble();

        System.out.print("Manager Approval (true/false): ");
        boolean approval = sc.nextBoolean();

        emp.updateSalary(newSalary, approval);

        emp.generateReport();

        sc.close();
    }
}