import java.util.HashMap;

public class EmployeeOperations {

    HashMap<Integer, Employee> employees = new HashMap<>();

    void addEmployee(Employee e) {
        employees.put(e.employeeId, e);
    }

    void displayEmployees() {
        for (var entry : employees.entrySet()) {
            entry.getValue().display();
        }
    }

    void searchEmployee(int id) {
        Employee e = employees.get(id);

        if (e != null) {
            e.display();
        } else {
            System.out.println("Employee not found");
        }
    }

    void checkEmployee(int id) {
        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists");
        } else {
            System.out.println("Employee ID does not exist");
        }
    }

    void updateSalary(int id, double salary) {
        Employee e = employees.get(id);

        if (e != null) {
            e.salary = salary;
            System.out.println("HashMap salary updated");
        } else {
            System.out.println("Employee not found");
        }
    }

    void removeEmployee(int id) {
        Employee e = employees.remove(id);

        if (e != null) {
            System.out.println("Employee removed from HashMap");
        } else {
            System.out.println("Employee not found");
        }
    }

    void displayByDepartment(String dept) {
        boolean found = false;

        for (Employee e : employees.values()) {
            if (e.department.equalsIgnoreCase(dept)) {
                e.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees in this department");
        }
    }
}