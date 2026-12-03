package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import dao.StudentDao;
import model.Student;

@WebServlet("/saveStudent")
public class SaveStudent extends HttpServlet {

	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		try {
			String studentName=req.getParameter("studentName");
			int studentAge=Integer.parseInt(req.getParameter("studentAge"));
			Double studentMark=Double.parseDouble(req.getParameter("studentMark"));
			String studentsatuts=req.getParameter("studentStatus");
			
			Student student=new Student();
			
			student.setStudentName(studentName);
			student.setStudentAge(studentAge);
			student.setStudentMark(studentMark);
			student.setStudentStatus(studentsatuts);
			
			StudentDao studentDao=new StudentDao();
			
			boolean saveFlag= studentDao.insertStudent(student);
			
			if(saveFlag) {
				resp.sendRedirect("studentServlet");
			}else {
				resp.sendRedirect("error");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
}
