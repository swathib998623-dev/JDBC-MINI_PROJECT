

import java.sql.*;
import java.util.Scanner;

public class studentRecordSystem {
    static final String DB_URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";       // your MySQL username
    static final String PASS = "Swathb@R123";   // your MySQL password
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            System.out.println("✅ Connected to Database!");
            int choice;

            do {
                System.out.println("\n===== Student Record System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Search Student");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> addStudent(conn);
                    case 2 -> viewStudents(conn);
                    case 3 -> updateStudent(conn);
                    case 4 -> deleteStudent(conn);
                    case 5 -> searchStudent(conn);
                    case 6 -> System.out.println("Exiting... Bye!");
                    default -> System.out.println("Invalid choice, try again!");
                }
            } while (choice != 6);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 1. Add Student
    private static void addStudent(Connection conn) throws SQLException {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setInt(3, age);
            stmt.setString(4, course);
            stmt.setString(5, email);
            stmt.setString(6, contact);
            stmt.executeUpdate();
            System.out.println("✅ Student added successfully!");
        }
    }

    // 2. View All Students
    private static void viewStudents(Connection conn) throws SQLException {
        String sql = "SELECT * FROM students";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- All Students ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Age: %d | Course: %s | Email: %s | Contact: %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getInt("age"),
                        rs.getString("course"), rs.getString("email"), rs.getString("contact"));
            }
        }
    }

    // 3. Update Student
    private static void updateStudent(Connection conn) throws SQLException {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new Course: ");
        String course = sc.nextLine();
        System.out.print("Enter new Contact: ");
        String contact = sc.nextLine();

        String sql = "UPDATE students SET course=?, contact=? WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, course);
            stmt.setString(2, contact);
            stmt.setInt(3, id);
            int rows = stmt.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Student updated successfully!");
            else
                System.out.println("⚠ Student not found!");
        }
    }

    // 4. Delete Student
    private static void deleteStudent(Connection conn) throws SQLException {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM students WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Student deleted successfully!");
            else
                System.out.println("⚠ Student not found!");
        }
    }

    // 5. Search Student
    private static void searchStudent(Connection conn) throws SQLException {
        System.out.print("Search by (1) ID or (2) Name? ");
        int option = sc.nextInt();
        sc.nextLine();

        String sql;
        if (option == 1) {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sql = "SELECT * FROM students WHERE id=" + id;
        } else {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            sql = "SELECT * FROM students WHERE name LIKE '%" + name + "%'";
        }

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Search Results ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Age: %d | Course: %s | Email: %s | Contact: %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getInt("age"),
                        rs.getString("course"), rs.getString("email"), rs.getString("contact"));
            }
        }
    }
}