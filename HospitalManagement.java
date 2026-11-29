import java.sql.*;
import java.util.Scanner;


class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Patient extends Person {
    private int patientId;
    private String disease;
    private String doctorName;
    private double consultationFee;

    Patient(int id, String name, int age, String disease,
            String doctorName, double fee) {
        super(name, age);
        this.patientId = id;
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = fee;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDisease() {
        return disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nPatient ID: " + patientId);
        super.displayDetails();
        System.out.println("Disease: " + disease);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

class Doctor extends Person {
    private String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nDoctor Details");
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/hospitaldb";
        String username = "root";
        String password = "YOUR_PASSWORD";

        return DriverManager.getConnection(url, username, password);
    }
}

class PatientDAO {

    void addPatient(Patient p) {
        String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            ps.executeUpdate();
            System.out.println("Patient registered successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void viewPatients() {
        String sql = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("\nPatient ID: " + rs.getInt("patientId"));
                System.out.println("Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor: " + rs.getString("doctorName"));
                System.out.println("Fee: " + rs.getDouble("consultationFee"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void searchPatient(int id) {
        String sql = "SELECT * FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\nPatient Found!");
                    System.out.println("ID: " + rs.getInt("patientId"));
                    System.out.println("Name: " + rs.getString("patientName"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Disease: " + rs.getString("disease"));
                    System.out.println("Doctor: " + rs.getString("doctorName"));
                    System.out.println("Fee: " + rs.getDouble("consultationFee"));
                } else {
                    System.out.println("Patient not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void updateDoctor(int id, String doctorName) {
        String sql = "UPDATE patients SET doctorName = ? WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctorName);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Doctor assignment updated!");
            else
                System.out.println("Patient not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void deletePatient(int id) {
        String sql = "DELETE FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Patient deleted successfully!");
            else
                System.out.println("Patient not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

public class HospitalManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();
        int choice;

        do {
            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");
            System.out.println("1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctor = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = sc.nextDouble();

                    Patient p = new Patient(id, name, age,
                                            disease, doctor, fee);
                    dao.addPatient(p);
                    break;

                case 2:
                    dao.viewPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    dao.searchPatient(id);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Doctor Name: ");
                    doctor = sc.nextLine();

                    dao.updateDoctor(id, doctor);
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    dao.deletePatient(id);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
