package controller;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.StudentService;

@WebServlet("/delt")
public class deletControl extends HttpServlet
{
	StudentService  service= new StudentService ();
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		
		int roll=Integer.parseInt(req.getParameter("rol"));
		
		try {
			service.deleteStudent(roll);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		res.sendRedirect("dlt.html");
	}
}
