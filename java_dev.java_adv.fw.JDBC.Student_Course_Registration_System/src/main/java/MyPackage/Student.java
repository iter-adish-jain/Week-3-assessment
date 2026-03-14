package MyPackage;

import java.sql.*;
import java.util.Scanner;

public class Student {

    static Scanner sc = new Scanner(System.in);

    private static final String URL = "jdbc:mysql://localhost:3306/student-registration-db";
    private static final String USER = "root";
    private static final String PASSWORD = "Adish@2003";

    // CHECK ID EXISTS
    private static boolean idExists(int id) {

        String query = "SELECT id FROM student WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println("Error checking ID: " + e.getMessage());
            return false;
        }
    }

    // ADD STUDENT
    static void addStudent() {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Course: ");
            String course = sc.nextLine().trim();

            System.out.print("Enter Semester: ");
            int semester = sc.nextInt();
            sc.nextLine();

            if (name.isEmpty() || course.isEmpty()) {
                System.out.println("Name or Course cannot be empty.");
                return;
            }

            String query = "INSERT INTO student(name,course,semester) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, name);
            ps.setString(2, course);
            ps.setInt(3, semester);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    int id = rs.getInt(1);

                    System.out.println("Student added successfully");
                    System.out.println("ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Course: " + course);
                    System.out.println("Semester: " + semester);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    // SEARCH STUDENT
    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!idExists(id)) {
            System.out.println("Student ID not found.");
            return;
        }

        String query = "SELECT * FROM student WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Semester: " + rs.getInt("semester"));

            }

        } catch (SQLException e) {
            System.out.println("Error searching student: " + e.getMessage());
        }
    }

    // UPDATE COURSE
    static void updateCourse() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!idExists(id)) {
            System.out.println("Student ID not found.");
            return;
        }

        System.out.print("Enter New Course: ");
        String newCourse = sc.nextLine();

        if (newCourse.isEmpty()) {
            System.out.println("Course cannot be empty.");
            return;
        }

        String query = "UPDATE student SET course=? WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, newCourse);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Course updated successfully");
            }

        } catch (SQLException e) {
            System.out.println("Error updating course: " + e.getMessage());
        }
    }

    // DELETE STUDENT
    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!idExists(id)) {
            System.out.println("Student ID not found.");
            return;
        }

        String query = "DELETE FROM student WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }

}