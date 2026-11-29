import java.util.TreeMap;

public class SalaryOperations {

    TreeMap<Integer, Double> salaries = new TreeMap<>();

    void addSalary(int id, double salary) {
        salaries.put(id, salary);
    }

    void displaySalaries() {
        for (var entry : salaries.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

    void searchSalary(int id) {
        if (salaries.containsKey(id)) {
            System.out.println("Salary: ₹" + salaries.get(id));
        } else {
            System.out.println("Employee not found");
        }
    }

    void highestSalary() {
        if (salaries.isEmpty()) {
            System.out.println("No employee records");
            return;
        }

        double max = Double.MIN_VALUE;

        for (double salary : salaries.values()) {
            if (salary > max) {
                max = salary;
            }
        }

        System.out.println("Highest Salary: ₹" + max);
    }

    void lowestSalary() {
        if (salaries.isEmpty()) {
            System.out.println("No employee records");
            return;
        }

        double min = Double.MAX_VALUE;

        for (double salary : salaries.values()) {
            if (salary < min) {
                min = salary;
            }
        }

        System.out.println("Lowest Salary: ₹" + min);
    }

    void averageSalary() {
        if (salaries.isEmpty()) {
            System.out.println("No employee records");
            return;
        }

        double total = 0;

        for (double salary : salaries.values()) {
            total += salary;
        }

        System.out.println("Average Salary: ₹" +
                (total / salaries.size()));
    }

    void displayAbove50000() {
        for (var entry : salaries.entrySet()) {
            if (entry.getValue() > 50000) {
                System.out.println(entry.getKey() + " " +
                        entry.getValue());
            }
        }
    }

    void updateSalary(int id, double salary) {
        if (salaries.containsKey(id)) {
            salaries.put(id, salary);
            System.out.println("TreeMap salary updated");
        }
    }
}