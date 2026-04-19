package controller;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.StudentService;

@WebServlet("/action")
public class insertControl extends HttpServlet 
{
	StudentService  service= new StudentService ();
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		String name= req.getParameter("nam1");
		int roll=Integer.parseInt(req.getParameter("roll"));
		String Dob=req.getParameter("dob");
		try {
			service.insrtStudent(name, roll, Dob);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		res.sendRedirect("next.html");
	}
}
