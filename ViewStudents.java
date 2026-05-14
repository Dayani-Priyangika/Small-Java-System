import java.sql.*;
public class ViewStudents {
public static void main(String[] args) throws Exception {
Connection con = DBConnection.getConnection();
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM students");
while (rs.next()) {
System.out.println(
rs.getInt("id") + " " +
rs.getString("name") + " " +
rs.getString("program") + " " +
rs.getInt("year") + " " +
rs.getDouble("fee")
);
}
con.close();
}
}