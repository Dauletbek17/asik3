import java.sql.*;
import java.util.Scanner;

class Person {
    protected String id, name, email;
    public Person(String id, String name, String email) {
        this.id = id; this.name = name; this.email = email;
    }
}

class Professor extends Person {
    private String department;
    private double rating;

    public Professor(String id, String name, String email, String department, double rating) {
        super(id, name, email);
        this.department = department;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Professor [ID: " + id + ", Name: " + name + ", Email: " + email +
                ", Dept: " + department + ", Rating: " + rating + "]";
    }
}

public class Main {
    static final String URL = "jdbc:postgresql://localhost:5432/dboop";
    static final String USER = "postgres";
    static final String PASS = "Daulet140";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- UNIVERSITY DB ---");
            System.out.println("1. Create Professor");
            System.out.println("2. Read Professors");
            System.out.println("3. Update Rating");
            System.out.println("4. Delete Professor");
            System.out.println("0. Exit");
            System.out.print("Action: ");

            String choice = sc.nextLine();

            try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
                if (choice.equals("1")) {
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Dept: "); String dept = sc.nextLine();
                    System.out.print("Rating: "); double rate = Double.parseDouble(sc.nextLine());

                    String sql = "INSERT INTO professors (id, name, email, department, rating) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, id); ps.setString(2, name); ps.setString(3, email);
                    ps.setString(4, dept); ps.setDouble(5, rate);
                    ps.executeUpdate();
                    System.out.println("Done.");

                } else if (choice.equals("2")) {
                    Statement st = conn.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM professors");
                    while (rs.next()) {
                        Professor p = new Professor(
                                rs.getString("id"), rs.getString("name"),
                                rs.getString("email"), rs.getString("department"),
                                rs.getDouble("rating")
                        );
                        System.out.println(p);
                    }

                } else if (choice.equals("3")) {
                    System.out.print("ID: "); String upId = sc.nextLine();
                    System.out.print("New Rating: "); double newRate = Double.parseDouble(sc.nextLine());

                    String sql = "UPDATE professors SET rating = ? WHERE id = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setDouble(1, newRate);
                    ps.setString(2, upId);
                    ps.executeUpdate();
                    System.out.println("Updated.");

                } else if (choice.equals("4")) {
                    System.out.print("ID: "); String delId = sc.nextLine();
                    String sql = "DELETE FROM professors WHERE id = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, delId);
                    ps.executeUpdate();
                    System.out.println("Deleted.");

                } else if (choice.equals("0")) {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}