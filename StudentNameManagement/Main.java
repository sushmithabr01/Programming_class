import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        NameOperations op = new NameOperations();
        StudentDAO dao = new StudentDAO();

        dao.retrieveStudents(op);

        while (true) {

            System.out.println("\n===== STUDENT NAME MANAGEMENT =====");
            System.out.println("1. Display Student Names");
            System.out.println("2. Search Student Name");
            System.out.println("3. Add Student Name");
            System.out.println("4. Remove Student Name");
            System.out.println("5. Display Total Unique Names");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    op.displayNames();
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    op.searchName(sc.next());
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Student Name: ");
                    String name = sc.next();

                    System.out.print("Enter Department: ");
                    String dept = sc.next();

                    if (!op.names.contains(name)) {
                        Student s = new Student(id, name, dept);
                        dao.insertStudent(s);
                        op.addName(name);
                    } else {
                        System.out.println("Name already exists");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student Name: ");
                    op.removeName(sc.next());
                    break;

                case 5:
                    op.displaySize();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}