package MyPackage;

import java.sql.*;
import java.util.Scanner;

public class Member {

    static Scanner sc = new Scanner(System.in);

    private static final String URL = "jdbc:mysql://localhost:3306/gym_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Adish@2003";

    // CHECK ID EXISTS
    private static boolean idExists(int id) {

        String query = "SELECT id FROM member WHERE id=?";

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

    // ADD MEMBER
    static void addMember() {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Membership Type: ");
            String membershipType = sc.nextLine().trim();

            System.out.print("Enter Fee: ");
            double fee = sc.nextDouble();
            sc.nextLine();

            if (name.isEmpty() || membershipType.isEmpty()) {
                System.out.println("Fields must not be empty");
                return;
            }

            if (!(membershipType.equalsIgnoreCase("Basic") ||
                  membershipType.equalsIgnoreCase("Standard") ||
                  membershipType.equalsIgnoreCase("Premium"))) {

                System.out.println("Membership Type must be Basic, Standard or Premium");
                return;
            }

            if (fee <= 0) {
                System.out.println("Fee must be positive");
                return;
            }

            String query = "INSERT INTO member(name, membershipType, fee) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, name);
            ps.setString(2, membershipType);
            ps.setDouble(3, fee);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {

                    int id = rs.getInt(1);

                    System.out.println("Member added successfully");
                    System.out.println("ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Membership Type: " + membershipType);
                    System.out.println("Fee: " + fee);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error adding member: " + e.getMessage());
        }
    }

    // SEARCH MEMBER
    static void searchMember() {

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!idExists(id)) {
            System.out.println("Member ID not found.");
            return;
        }

        String query = "SELECT * FROM member WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Membership Type: " + rs.getString("membershipType"));
                System.out.println("Fee: " + rs.getDouble("fee"));

            }

        } catch (SQLException e) {
            System.out.println("Error searching member: " + e.getMessage());
        }
    }

    // UPDATE FEE
    static void updateFee() {

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!idExists(id)) {
            System.out.println("Member ID not found.");
            return;
        }

        System.out.print("Enter New Fee: ");
        double newFee = sc.nextDouble();
        sc.nextLine();

        if (newFee <= 0) {
            System.out.println("Fee must be positive");
            return;
        }

        String query = "UPDATE member SET fee=? WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newFee);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Membership fee updated successfully");
            }

        } catch (SQLException e) {
            System.out.println("Error updating fee: " + e.getMessage());
        }
    }

    // DELETE MEMBER
    static void deleteMember() {

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!idExists(id)) {
            System.out.println("Member ID not found.");
            return;
        }

        String query = "DELETE FROM member WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member deleted successfully");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting member: " + e.getMessage());
        }
    }
}