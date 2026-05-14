import java.sql.*;
public class UpdateStudent {
public static void main(String[] args) throws Exception {
Connection con = DBConnection.getConnection();
String sql = "UPDATE students SET fee = ? WHERE name = ?";
PreparedStatement ps = con.prepareStatement(sql);
ps.setDouble(1, 130000);
ps.setString(2, "Suresh");
ps.executeUpdate();
System.out.println("Student updated successfully");
con.close();
}
}