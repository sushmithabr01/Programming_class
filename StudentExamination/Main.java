import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ResultOperations dao = new ResultDAO();

        int choice;

        do {
            System.out.println("\n===== STUDENT EXAMINATION MANAGEMENT =====");
            System.out.println("1. Insert Result");
            System.out.println("2. Retrieve Result");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Result");
            System.out.println("5. Display Students Above 80");
            System.out.println("6. Calculate Average Marks");
            System.out.println("7. Display Highest Marks");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Result ID: ");
                    int rid = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    String result = marks >= 35 ? "Pass" : "Fail";

                    StudentResult s = new StudentResult(
                        rid, sid, name, subject, marks, result
                    );

                    dao.insertResult(s);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    sid = sc.nextInt();

                    dao.retrieveResult(sid);
                    break;

                case 3:
                    System.out.print("Enter Result ID: ");
                    rid = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    marks = sc.nextInt();

                    dao.updateMarks(rid, marks);
                    break;

                case 4:
                    System.out.print("Enter Result ID: ");
                    rid = sc.nextInt();

                    dao.deleteResult(rid);
                    break;

                case 5:
                    dao.displayAbove80();
                    break;

                case 6:
                    dao.calculateAverage();
                    break;

                case 7:
                    dao.displayHighestMarks();
                    break;

                case 8:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}