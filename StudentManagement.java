import java.sql.*;
import java.util.Scanner;
public class StudentManagement {
    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "root");
    }
    public static void addStudent() {

        try {
            Connection con = getConnection();

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            String sql =
                    "INSERT INTO students VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,course);
            ps.setString(4,email);

            int row = ps.executeUpdate();

            System.out.println(row + " Student Added");

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
    public static void viewStudents() {

        try {
            Connection con = getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM students");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("studentId")+" "
                                + rs.getString("studentName")+" "
                                + rs.getString("course")+" "
                                + rs.getString("email"));
            }

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
    public static void searchStudent() {

        try {
            Connection con = getConnection();

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String sql =
                    "SELECT * FROM students WHERE studentId=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                        rs.getInt(1)+" "
                                + rs.getString(2)+" "
                                + rs.getString(3)+" "
                                + rs.getString(4));
            }
            else {
                System.out.println("Student Not Found");
            }

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
    public static void updateStudent() {

        try {

            Connection con = getConnection();

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Course: ");
            String course = sc.nextLine();

            String sql =
                    "UPDATE students SET course=? WHERE studentId=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,course);
            ps.setInt(2,id);

            int row = ps.executeUpdate();

            System.out.println(row + " Student Updated");

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
    public static void deleteStudent() {

        try {

            Connection con = getConnection();

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String sql =
                    "DELETE FROM students WHERE studentId=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);

            int row = ps.executeUpdate();

            System.out.println(row + " Student Deleted");

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Program Closed");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
