import dao.StudentDAO;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        dao.loadData();

        int choice;

        do {
            System.out.println("\n===== STUDENT ACADEMIC MANAGEMENT =====");
            System.out.println("1. Display All Students");
            System.out.println("2. Search Student");
            System.out.println("3. Display Departments");
            System.out.println("4. Display Unique Marks");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Marks Above 80");
            System.out.println("7. Update Student Marks");
            System.out.println("8. Delete Student");
            System.out.println("9. Complete Academic Report");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.displayStudents();
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    dao.searchStudent(sc.nextInt());
                    break;

                case 3:
                    dao.displayDepartments();
                    break;

                case 4:
                    dao.displayUniqueMarks();
                    break;

                case 5:
                    dao.calculateAverage();
                    break;

                case 6:
                    dao.displayAbove80();
                    break;

                case 7:
                    System.out.print("Enter mark ID: ");
                    int markId = sc.nextInt();

                    System.out.print("Enter new marks: ");
                    int marks = sc.nextInt();

                    dao.updateMarks(markId, marks);
                    break;

                case 8:
                    System.out.print("Enter student ID: ");
                    dao.deleteStudent(sc.nextInt());
                    break;

                case 9:
                    dao.academicReport();
                    break;

                case 10:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 10);

        sc.close();
    }
}