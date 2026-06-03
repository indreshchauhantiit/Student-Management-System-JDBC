import java.sql.*;

public class DeleteStudent {
    public static void main(String[] args) {

        try {
            Connection con =
                    DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/studentdb",
                            "root",
                            "root");

            String sql =
                    "DELETE FROM students WHERE studentId=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, 103);

            int row = ps.executeUpdate();

            System.out.println(row + " row deleted");

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
