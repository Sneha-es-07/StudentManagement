package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.protocol.Resultset;

import model.Login;

public class LoginDao {
	
	Connection conn=null;
	PreparedStatement pstmt=null;
	ResultSet rs=null;
	
	//--------------Check Login-----------------------------
	public boolean checkLogin(Login login) {
		
		boolean flagLogin=false;
		
		try{
			conn=DBConnection.getConnection();
			pstmt=conn.prepareStatement("SELECT * FROM login  WHERE username=? AND password=?");
			pstmt.setString(1, login.getUserName());
			pstmt.setString(2, login.getPassWord());
			rs=pstmt.executeQuery();
			
			while(rs.next()) {
				
				flagLogin=true;
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return flagLogin;
		
	}

}
