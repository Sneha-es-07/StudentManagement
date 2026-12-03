package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.StudentDao;
import model.Student;

@WebServlet("/studentServlet")
public class StudentServlet extends HttpServlet {

	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		doPost(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session=req.getSession();
		String userName=(String) session.getAttribute("userName");
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
        out.println("<html>");
        out.println("<body>");
        out.println("<h1>Student Details</h1>");    
        out.println("<h2> Welcome "+userName+"</h2>"); 
        
        // -----------------------------------------
        // CREATE STUDENT FORM
        // -----------------------------------------
        out.println("<form name='student' method='post'" + " action='saveStudent'>");
        out.println(
        		"Student Name "
                + "<input type='text' "
                + "name='studentName' "
                + "required/>"
            );
        
        out.println("<br><br>");
        out.println(
            "Student Age "
            + "<input type='number' "
            + "name='studentAge' "
            + "required/>"
        );
        
        out.println("<br><br>");
        out.println(
            "Student Mark "
            + "<input type='number' "
            + "step='0.01' "
            + "name='studentMark' "
            + "required/>"
        );
        out.println("<br><br>");
        out.println(
            "Student Status "
            + "<input type='text' "
            + "name='studentStatus' "
            + "required/>"
        );
        out.println("<br><br>");
        out.println(
            "<input type='submit' "
            + "value='Save'/>"
        );
        out.println("</form>");
        out.println("<br><br>");
        
     // -----------------------------------------
        // DISPLAY STUDENTS
        // -----------------------------------------
        out.println("<table border='1'>");
        out.println("<tr>");
        out.println("<th>SLNO</th>");
        out.println("<th>STUDENT NAME</th>");
        out.println("<th>STUDENT AGE</th>");
        out.println("<th>STUDENT MARK</th>");
        out.println("<th>STUDENT STATUS</th>");
        out.println("<th>EDIT</th>");
        out.println("<th>DELETE</th>");
        out.println("</tr>");
        StudentDao studentDAO =new StudentDao();
        List<Student> listStudents = studentDAO.getAllStudent();
        int i = 1;
        for (Student student : listStudents) {
            out.println("<tr>");
            out.println(
                "<td>" + i + "</td>"
            );
            out.println(
                "<td>"
                + student.getStudentName()
                + "</td>"
            );
            out.println(
                    "<td>"
                    + student.getStudentAge()
                    + "</td>"
                );
            out.println(
                "<td>"
                + student.getStudentMark()
                + "</td>"
            );
            out.println(
                "<td>"
                + student.getStudentStatus()
                + "</td>"
            );
            // EDIT
            out.println(
                "<td>"
                + "<a href='editStudent?sId="
                + student.getStudentId()
                + "'>Edit</a>"
                + "</td>"
            );
            // DELETE
            out.println(
                "<td>"
                + "<a href='deleteStudent?sId="
                + student.getStudentId()
                + "' "
                + "onclick=\"return confirm("
                + "'Are you sure you want to delete?');\">"
                + "Delete</a>"
                + "</td>"
            );
            out.println("</tr>");
            i++;
        }
        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
        
	
	

}
