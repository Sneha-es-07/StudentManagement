package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.StudentDao;
import model.Student;

@WebServlet("/editStudent")
public class EditServlet extends HttpServlet {


	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		PrintWriter out=resp.getWriter();
		
		try {
			int SId=Integer.parseInt(req.getParameter("sId"));
			
			StudentDao stuDao=new StudentDao();
			Student student=stuDao.getStudentById(SId);
			
			
			if(student==null) {
				resp.sendRedirect("error");
				return;
			}
			
			out.println("<html>");
			out.println("<body>");
			out.println("<h1>Edit Student Details</h1>");
			out.println("<form method='post' " + "action='updateStudent'>");

			// VERY IMPORTANT
			// Send the student ID to UpdateStudent
			
			out.println("<input type='hidden' " + "name='studentId' " + "value='" 
					+ student.getStudentId()+ "'/>");
			out.println("<br>");
			
			out.println("Student Name " + "<input type='text' " + "name='studentName' " + "value='"
					+ student.getStudentName() + "' required/>");
			out.println("<br><br>");
			
			out.println("Student Age " + "<input type='number' " + "step='0.01' " 
					+ "name='studentAge' "+ "value='"+ student.getStudentAge() + "' required/>");
			out.println("<br><br>");
			
			out.println("Student Mark " + "<input type='number' " + "step='0.01' " 
					+ "name='studentMark' "+ "value='"+ student.getStudentMark() + "' required/>");
			out.println("<br><br>");
			
			out.println("Student Status " + "<input type='text' " + "name='studentStatus' " + "value='"
					+ student.getStudentStatus() + "' required/>");
			out.println("<br><br>");
			
			out.println("<input type='submit' " + "value='Update'/>");
			out.println("</form>");

			out.println("</body>");
			out.println("</html>");

			out.close();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
}
