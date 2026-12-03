package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.LoginDao;
import model.Login;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {


	private static final long serialVersionUID = 1L;
	boolean flagLogin=false;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		//get values from UI
		String userName=req.getParameter("username");
		String password=req.getParameter("password");
		
		Login login=new Login();	//model class object
		
		login.setUserName(userName); //calling setter method
		login.setPassWord(password);
		
		LoginDao loginDao=new LoginDao();	//Dao object
		flagLogin= loginDao.checkLogin(login);
		
		if(flagLogin) {
			HttpSession session=req.getSession();
			session.setAttribute("userName", userName);  //Store username in session
			resp.sendRedirect("studentServlet");	//doGet()->redirect
		}else {
			resp.sendRedirect("index.html");
		}
		
	}

}
