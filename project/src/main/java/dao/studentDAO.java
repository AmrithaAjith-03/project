package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class studentDAO 
{
	public Connection connection() throws SQLException, ClassNotFoundException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/basic","root","root");
	return con;
			
	}
}
