import java.util.LinkedHashSet;

public class NameOperations {

    LinkedHashSet<String> names = new LinkedHashSet<>();

    void addName(String name) {
        if (names.add(name)) {
            System.out.println("Student name added");
        } else {
            System.out.println("Name already exists");
        }
    }

    void displayNames() {
        System.out.println("Student Names:");

        for (String name : names) {
            System.out.println(name);
        }
    }

    void searchName(String name) {
        if (names.contains(name)) {
            System.out.println("Student name found");
        } else {
            System.out.println("Student name not found");
        }
    }

    void removeName(String name) {
        if (names.remove(name)) {
            System.out.println("Student name removed");
        } else {
            System.out.println("Student name not found");
        }
    }

    void displaySize() {
        System.out.println("Total Unique Names: " + names.size());
    }
}