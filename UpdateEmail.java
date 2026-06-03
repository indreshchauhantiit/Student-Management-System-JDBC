import java.sql.*;

public class UpdateEmail {
    public static void main(String[] args) {

        try {
            Connection con =
                    DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/studentdb",
                            "root",
                            "root");

            String sql =
                    "UPDATE students SET email=? WHERE studentName=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, "aisha123@gmail.com");
            ps.setString(2, "Aisha");

            int row = ps.executeUpdate();

            System.out.println(row + " row updated");

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
