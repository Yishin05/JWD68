package Repository;

import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.Connection;

public class DBConnection {
	
	
	static Connection con=null;

	public static Connection getConnection() {
		
		 try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
	xx		 
			 con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jwd68","root","Password2005");
			System.out.println("con:"+con);
			
			
		 }catch (ClassNotFoundException e) {
			 System.out.println("Diver error: "+e.getMessage());
		 }catch (SQLException e) {
			 System.out.println("Connection error : "+e.getMessage());
		 }
		
		return con;

	}

}
