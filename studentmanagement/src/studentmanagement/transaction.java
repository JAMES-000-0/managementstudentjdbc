package studentmanagement;
import java.sql.*;
public class transaction {
	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/college";
		String username = "root";
		String password = "1234";
		String Query = "insert into student values(?,?,?)";
		String Query1 = "update student set name = 'shreeS' where id = 101";
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			con.setAutoCommit(false);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.setInt(1, 101);
			pst.setString(2, "shree");
			pst.setString(3, "shree@gmail.com");
			pst.executeUpdate();
			PreparedStatement pst1 = con.prepareStatement(Query1);
			pst1.executeUpdate();
			con.commit();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
