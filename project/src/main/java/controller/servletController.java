package controller;

import java.io.IOException;
import java.sql.SQLException;

import entity.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.StudentService;

@WebServlet("/control")
public class servletController extends HttpServlet
{
	StudentService  service= new StudentService ();
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		String name= req.getParameter("name");
		Student st=null;
		try {
			 st=service.getStudent(name);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		req.setAttribute("student", st);
		RequestDispatcher rq=req.getRequestDispatcher("display.jsp");
		rq.forward(req, res);
	}
		
}
