public class Employee {
    int employeeId;
    String employeeName;
    String department;
    double salary;

    Employee(int id, String name, String dept, double salary) {
        this.employeeId = id;
        this.employeeName = name;
        this.department = dept;
        this.salary = salary;
    }

    void display() {
        System.out.println(employeeId + " " + employeeName + " "
                + department + " " + salary);
    }
}