package studentmanagement;

import java.sql.*;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class getstudent {
	public void get() {
		  try {
			  String url="jdbc:mysql://127.0.0.1:3306/college";
			  String username="root";
			  String password="1234";
			  String Query="select * from student";
			  Connection con=DriverManager.getConnection(url,username,password);
			  Statement st=con.createStatement();
			  ResultSet rs=st.executeQuery(Query);
			  while(rs.next()) {
				  System.out.println("user id:"+ rs.getInt(1));
				  System.out.println("user id:"+ rs.getString(2));
				  System.out.println("user id:"+ rs.getString(3));
			  }
			  con.close();
			
	  }
	   catch(Exception e){
		   e.printStackTrace();
	   }
		   
	   }
	  public static void main(String[]args) {
		  getstudent obj=new getstudent();
		  obj.get();
		  }
}
