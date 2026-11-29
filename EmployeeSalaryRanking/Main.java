import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SalaryOperations op = new SalaryOperations();
        EmployeeDAO dao = new EmployeeDAO();

        dao.retrieveEmployees(op);

        while (true) {

            System.out.println("\n===== EMPLOYEE SALARY RANKING =====");
            System.out.println("1. Display All Salaries");
            System.out.println("2. Search Employee Salary");
            System.out.println("3. Highest Salary");
            System.out.println("4. Lowest Salary");
            System.out.println("5. Average Salary");
            System.out.println("6. Display Salary Above 50000");
            System.out.println("7. Update Employee Salary");
            System.out.println("8. Display MySQL Aggregate Results");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    op.displaySalaries();
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    op.searchSalary(sc.nextInt());
                    break;

                case 3:
                    op.highestSalary();
                    break;

                case 4:
                    op.lowestSalary();
                    break;

                case 5:
                    op.averageSalary();
                    break;

                case 6:
                    op.displayAbove50000();
                    break;

                case 7:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double salary = sc.nextDouble();

                    if (op.salaries.containsKey(id)) {
                        if (dao.updateSalary(id, salary)) {
                            op.updateSalary(id, salary);
                            System.out.println("Salary updated successfully");
                        } else {
                            System.out.println("Database update failed");
                        }
                    } else {
                        System.out.println("Employee not found");
                    }
                    break;

                case 8:
                    dao.displayAggregate();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}