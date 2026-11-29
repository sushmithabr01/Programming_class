package dao;

import java.sql.*;
import java.util.*;
import model.Student;
import model.StudentMarks;
import util.DBConnection;

public class StudentDAO {

    ArrayList<Student> students = new ArrayList<>();
    ArrayList<StudentMarks> allMarks = new ArrayList<>();

    HashSet<String> departments = new HashSet<>();
    HashMap<Integer, String> studentMap = new HashMap<>();
    TreeSet<Integer> uniqueMarks = new TreeSet<>();

    public void loadData() {

        students.clear();
        allMarks.clear();
        departments.clear();
        studentMap.clear();
        uniqueMarks.clear();

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                Student s = new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("department"),
                        rs.getInt("age")
                );

                students.add(s);
                departments.add(s.getDepartment());
                studentMap.put(s.getStudentId(), s.getStudentName());
            }

            rs = st.executeQuery("SELECT * FROM marks");

            while (rs.next()) {

                StudentMarks m = new StudentMarks(
                        rs.getInt("mark_id"),
                        rs.getInt("student_id"),
                        rs.getString("subject"),
                        rs.getInt("marks")
                );

                allMarks.add(m);
                uniqueMarks.add(m.getMarks());
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void displayStudents() {

        System.out.println("\nALL STUDENTS");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int id) {

        if (studentMap.containsKey(id)) {
            System.out.println("Student Name: " + studentMap.get(id));
        }
        else {
            System.out.println("Student not found");
        }
    }

    public void displayDepartments() {

        System.out.println("\nUNIQUE DEPARTMENTS");

        for (String d : departments) {
            System.out.println(d);
        }
    }

    public void displayUniqueMarks() {

        System.out.println("\nUNIQUE MARKS");

        for (int mark : uniqueMarks) {
            System.out.println(mark);
        }
    }

    public void calculateAverage() {

        System.out.println("\nAVERAGE MARKS");

        for (Student s : students) {

            int total = 0;
            int count = 0;

            for (StudentMarks m : allMarks) {

                if (m.getStudentId() == s.getStudentId()) {
                    total += m.getMarks();
                    count++;
                }
            }

            if (count > 0) {
                double average = (double) total / count;

                System.out.println(
                        s.getStudentName() + " : " + average);
            }
        }
    }

    public void displayAbove80() {

        System.out.println("\nMARKS ABOVE 80");

        for (StudentMarks m : allMarks) {

            if (m.getMarks() > 80) {

                for (Student s : students) {

                    if (s.getStudentId() == m.getStudentId()) {

                        System.out.println(
                                s.getStudentName() + " | "
                                + m.getSubject() + " | "
                                + m.getMarks());
                    }
                }
            }
        }
    }

    public void updateMarks(int markId, int newMarks) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE marks SET marks=? WHERE mark_id=?");

            ps.setInt(1, newMarks);
            ps.setInt(2, markId);

            int result = ps.executeUpdate();
            con.close();

            if (result > 0) {

                for (StudentMarks m : allMarks) {

                    if (m.getMarkId() == markId) {
                        m.setMarks(newMarks);
                        break;
                    }
                }

                uniqueMarks.clear();

                for (StudentMarks m : allMarks) {
                    uniqueMarks.add(m.getMarks());
                }

                System.out.println("Marks updated successfully");
            }
            else {
                System.out.println("Mark ID not found");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM students WHERE student_id=?");

            ps.setInt(1, id);

            int result = ps.executeUpdate();
            con.close();

            if (result > 0) {

                students.removeIf(s -> s.getStudentId() == id);
                allMarks.removeIf(m -> m.getStudentId() == id);

                studentMap.remove(id);

                departments.clear();
                uniqueMarks.clear();

                for (Student s : students) {
                    departments.add(s.getDepartment());
                }

                for (StudentMarks m : allMarks) {
                    uniqueMarks.add(m.getMarks());
                }

                System.out.println("Student deleted successfully");
            }
            else {
                System.out.println("Student not found");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void academicReport() {

        System.out.println("\n========== ACADEMIC REPORT ==========");

        for (Student s : students) {

            System.out.println("\nStudent ID: " + s.getStudentId());
            System.out.println("Name: " + s.getStudentName());
            System.out.println("Department: " + s.getDepartment());
            System.out.println("Age: " + s.getAge());

            int total = 0;
            int count = 0;

            System.out.println("Subject       Marks");

            for (StudentMarks m : allMarks) {

                if (m.getStudentId() == s.getStudentId()) {

                    System.out.println(
                            m.getSubject() + "          " + m.getMarks());

                    total += m.getMarks();
                    count++;
                }
            }

            if (count > 0) {
                System.out.println("Total Marks: " + total);
                System.out.println(
                        "Average: " + (double) total / count);
            }
            else {
                System.out.println("No marks available");
            }
        }
    }
}