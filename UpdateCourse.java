import java.sql.*;

public class UpdateCourse {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/studentdb",
                            "root",
                            "root");

            String sql =
                    "UPDATE students SET course=? WHERE studentId=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, "Data Science");
            ps.setInt(2, 102);

            int row = ps.executeUpdate();

            System.out.println(row + " row updated");

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
