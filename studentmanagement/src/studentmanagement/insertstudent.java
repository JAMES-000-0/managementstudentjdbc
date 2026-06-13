package studentmanagement;
import java.sql.*;
public class insertstudent {
  public void insert() {
	  try {
		  String url="jdbc:mysql://127.0.0.1:3306/college";
		  String username="root";
		  String password="1234";
		  String Query="insert into college.student values(?,?,?)";
		  Connection con=DriverManager.getConnection(url,username,password);
		  PreparedStatement pst=con.prepareStatement(Query);
		  pst.setInt(1, 2);
		  pst.setString(2, "james");
		  pst.setString(3, "jameso@gmail.com");
		  pst.executeUpdate();
		  con.close();
		  System.out.println("success");
  }
   catch(Exception e){
	   e.printStackTrace();
   }
	   
   }
  public static void main(String[]args) {
	  insertstudent obj=new insertstudent();
	  obj.insert();
	  }
}


