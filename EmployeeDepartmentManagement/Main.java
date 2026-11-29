import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeOperations op = new EmployeeOperations();
        EmployeeDAO dao = new EmployeeDAO();

        dao.retrieveEmployees(op);

        while (true) {

            System.out.println("\n===== EMPLOYEE DEPARTMENT MANAGEMENT =====");
            System.out.println("1. Display All Employees");
            System.out.println("2. Search Employee");
            System.out.println("3. Check Employee ID");
            System.out.println("4. Update Salary");
            System.out.println("5. Remove Employee");
            System.out.println("6. Display By Department");
            System.out.println("7. Add Employee");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    op.displayEmployees();
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    op.searchEmployee(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    op.checkEmployee(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double salary = sc.nextDouble();

                    Employee existing = op.employees.get(id);

                    if (existing != null) {
                        dao.updateSalary(id, salary);
                        op.updateSalary(id, salary);
                    } else {
                        System.out.println("Employee not found");
                    }
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    op.removeEmployee(sc.nextInt());
                    break;

                case 6:
                    System.out.print("Enter Department: ");
                    op.displayByDepartment(sc.next());
                    break;

                case 7:
                    System.out.print("Enter Employee ID: ");
                    int empId = sc.nextInt();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.next();

                    System.out.print("Enter Department: ");
                    String dept = sc.next();

                    System.out.print("Enter Salary: ");
                    double empSalary = sc.nextDouble();

                    Employee e = new Employee(empId, name, dept, empSalary);

                    dao.insertEmployee(e);
                    op.addEmployee(e);
                    break;

                case 8:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}