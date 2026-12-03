package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.StudentDao;
import model.Student;

@WebServlet("/updateStudent")
public class UpdateStudent extends HttpServlet {

	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		try {
			// Get Student ID
			int studentId=Integer.parseInt(req.getParameter("studentId"));
			
			//Get Update Values
			String studentName=req.getParameter("studentName");
			int studentAge=Integer.parseInt(req.getParameter("studentAge"));
			Double studentMark=Double.parseDouble(req.getParameter("studentMark"));
			String studentStatus=req.getParameter("studentStatus");
			
			//Create model object
			Student student=new Student();
			student.setStudentId(studentId);
			student.setStudentName(studentName);
			student.setStudentAge(studentAge);
			student.setStudentMark(studentMark);
			student.setStudentStatus(studentStatus);
			
			StudentDao studDao=new StudentDao();
			boolean updateFlag=studDao.updateStudent(student);
			
			if(updateFlag) {
				resp.sendRedirect("studentServlet");
			}else {
				resp.sendRedirect("error");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
}
