import java.sql.*;
public class DeleteStudent {
public static void main(String[] args) throws Exception {
Connection con = DBConnection.getConnection();
String sql = "DELETE FROM students WHERE name = ?";
PreparedStatement ps = con.prepareStatement(sql);
ps.setString(1, "Suresh");
ps.executeUpdate();
System.out.println("Student deleted successfully");
con.close();
}
}