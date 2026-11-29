public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s1 = new Student(
            101, "Smitha", 19, "CSE", "sushmitha@gmail.com"
        );

        Student s2 = new Student(
            102, "Priya", 20, "ECE", "priya@gmail.com"
        );

        Student s3 = new Student(
            103, "Rahul", 21, "IT", "rahul@gmail.com"
        );

        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);

        System.out.println("\n----- STUDENT DETAILS -----");

        dao.displayStudents();
    }
}