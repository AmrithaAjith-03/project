package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import dao.studentDAO;
import entity.Student;

public class StudentService 
{
	Student sc =new Student();
	studentDAO a=new studentDAO();
	public Student getStudent(String name) throws ClassNotFoundException, SQLException
	{
		Connection c=a.connection();
		Statement stmt=c.createStatement();
		String sql="Select * from student where name= ?" ;
		PreparedStatement st = c.prepareStatement(sql);
	    st.setString(1, name);
		
		ResultSet rs=st.executeQuery();
		if(rs.next())
			
		{
			sc.setName(rs.getString(1));
			sc.setRollno(rs.getInt(2));
			sc.setDob(rs.getString(3));
			
		}
		return sc;
}
	
	public void insrtStudent(String name,int rollno,String dob) throws ClassNotFoundException, SQLException
	{
		Connection c=a.connection();
		Statement stmt=c.createStatement();
		String sql="insert into student(name,rollno,dob)values('"+name+"',"+rollno+",'"+dob+"')";
		stmt.execute(sql);
		
	}
	public void updtestudent(String name,int rollno) throws SQLException, ClassNotFoundException
	{
	    Connection c = a.connection();
	    String sql="update student set name=? where rollno=?";
	    PreparedStatement st = c.prepareStatement(sql);
	    st.setString(1, name);
	   
	    st.setInt(2, rollno);
		st.executeUpdate();
	}
	public void deleteStudent(int rollno) throws ClassNotFoundException, SQLException
	{
	    Connection c = a.connection();
	    String sql="delete from student where rollno=?";
	    PreparedStatement st = c.prepareStatement(sql);
	  
	    st.setInt(1, rollno);
	   
	    st.execute();
		
		
	}
}