import java.sql.*;
import java.util.Scanner;

public class Main {
    
    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "Sagar";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n--- CRUD MENU ---");
                System.out.println("1. Insert");
                System.out.println("2. View");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // 🔥 FIX: consume newline

                switch (choice) {

                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine(); // 🔥 FIX: allow full name

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine(); // consume newline

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        String insertQuery = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";
                        PreparedStatement psInsert = conn.prepareStatement(insertQuery);
                        psInsert.setString(1, name);
                        psInsert.setInt(2, age);
                        psInsert.setString(3, course);

                        int rowsInserted = psInsert.executeUpdate();
                        System.out.println(rowsInserted > 0 ? "Record Inserted!" : "Insert Failed!");
                        psInsert.close();
                        break;

                    case 2:
                        String selectQuery = "SELECT * FROM students";
                        Statement st = conn.createStatement();
                        ResultSet rs = st.executeQuery(selectQuery);

                        System.out.println("\n--- Student Records ---");
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt("id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getInt("age") + " | " +
                                    rs.getString("course")
                            );
                        }

                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new Course: ");
                        String newCourse = sc.nextLine();

                        String updateQuery = "UPDATE students SET course=? WHERE id=?";
                        PreparedStatement psUpdate = conn.prepareStatement(updateQuery);
                        psUpdate.setString(1, newCourse);
                        psUpdate.setInt(2, updateId);

                        int rowsUpdated = psUpdate.executeUpdate();
                        System.out.println(rowsUpdated > 0 ? "Record Updated!" : "No record found!");
                        psUpdate.close();
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int deleteId = sc.nextInt();

                        String deleteQuery = "DELETE FROM students WHERE id=?";
                        PreparedStatement psDelete = conn.prepareStatement(deleteQuery);
                        psDelete.setInt(1, deleteId);

                        int rowsDeleted = psDelete.executeUpdate();
                        System.out.println(rowsDeleted > 0 ? "Record Deleted!" : "No record found!");
                        psDelete.close();
                        break;

                    case 5:
                        conn.close();
                        sc.close();
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.print StackTrace();
        }
    }
}