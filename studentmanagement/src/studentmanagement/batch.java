package studentmanagement;

import java.sql.*;

public class batch {
	public static void main(String[]args) {
		String url="jdbc:mysql://127.0.0.1:3306/college";
		  String username="root";
		  String password="1234";
		  try {
			  Connection con=DriverManager.getConnection(url,username,password);
			  Statement st=con.createStatement();
//			  st.addBatch("insert into student values(0,'jamees','jam1@gmail.com')");
//			  st.addBatch("insert into student values(0,'jameees','jame2@gmail.com')");
//			  st.addBatch("insert into student values(0,'jameesss','jamee3@gmail.com')");
//			  st.addBatch("insert into student values(0,'jameeas','jamss4@gmail.com')");
//			  st.executeBatch();
			  System.out.println("batch added successfully");
			  DatabaseMetaData dt=con.getMetaData();
			  System.out.println("Database name:"+dt.getDatabaseProductName());
			  System.out.println("Database version:"+dt.getDatabaseProductVersion());
			  System.out.println("Driver:"+dt.getDriverName());
		  }
		  catch(Exception e){
			  e.printStackTrace();
		  }     
	}

}
