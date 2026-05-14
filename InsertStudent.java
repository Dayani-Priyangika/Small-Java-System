import java.sql.Connection;
import java.sql.PreparedStatement;
public class InsertStudent {
public static void main(String[] args) throws Exception {
Connection con = DBConnection.getConnection();
String sql = "INSERT INTO students(name, program, year, fee) VALUES(?, ?, ?, ?)";
PreparedStatement ps = con.prepareStatement(sql);
ps.setString(1, "Suresh");
ps.setString(2, "ICT");
ps.setInt(3, 2);
ps.setDouble(4, 120000);
ps.executeUpdate();
System.out.println("Student inserted successfully");
con.close();
}
}
