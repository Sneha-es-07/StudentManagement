package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.StudentDao;
import model.Student;

@WebServlet("/deleteStudent")
public class DeleteServlet extends HttpServlet{

	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		try {
			int Sid=Integer.parseInt(req.getParameter("sId"));

			Student stud=new Student();
			
			stud.setStudentId(Sid);
			
			
			StudentDao stuDao=new StudentDao();
			
			boolean deleteFlag=stuDao.deleteStudent(stud);
			
			if(deleteFlag) {
				resp.sendRedirect("studentServlet");
			}else {
				resp.sendRedirect("error");
			}
		
		}catch (Exception e) {
		e.printStackTrace();
		}
		
	}

}
