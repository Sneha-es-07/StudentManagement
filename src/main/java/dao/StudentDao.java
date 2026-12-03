package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Student;

public class StudentDao {

	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	/*
	 * purpose:insert student details
	 * 
	 * @return: true if details are inserted
	 */
	public boolean insertStudent(Student student) {

		boolean insertFlag = false;

		String query = "INSERT INTO students (student_name,student_age,student_mark,student_status)VALUES (?,?,?,?)";
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(query);

			pstmt.setString(1, student.getStudentName());
			pstmt.setInt(2, student.getStudentAge());
			pstmt.setDouble(3, student.getStudentMark());
			pstmt.setString(4, student.getStudentStatus());

			int rowAffected = pstmt.executeUpdate();

			if (rowAffected > 0) {
				insertFlag = true;
				System.out.println("student inserted successfully");
			}
			
			conn.close();
			pstmt.close();

		} catch (SQLException e) {
			System.out.println("error while inserting student details");
			e.printStackTrace();
		}

		return insertFlag;
	}
	
	public boolean updateStudent(Student std) {

		boolean updateFlag = false;
		String query = "UPDATE students SET student_name=?, student_age=?, student_mark=?,student_status=? WHERE student_id=?";
		try {

			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(query);
			
			pstmt.setString(1, std.getStudentName());
			pstmt.setInt(2, std.getStudentAge());
			pstmt.setDouble(3, std.getStudentMark());
			pstmt.setString(4, std.getStudentStatus());
			pstmt.setInt(5, std.getStudentId());

			int rowAffected = pstmt.executeUpdate();

			if (rowAffected > 0) {
				updateFlag = true;
				System.out.println("student detailes are updated");
			} else {
				System.out.println("Studdent not found");
			}
			conn.close();
			pstmt.close();

		} catch (SQLException e) {
			System.out.println("error while updating student details");
			e.printStackTrace();
		}

		return updateFlag;
	}
	

	/*
	 * purpose:delete student
	 * 
	 * @return: true if student deleted
	 */

	public boolean deleteStudent(Student student) {
		boolean deleteFlag = false;
		String query = "DELETE FROM students WHERE student_id=?";
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(query);
			
			pstmt.setInt(1, student.getStudentId());
			int rowAffected = pstmt.executeUpdate();

			if (rowAffected > 0) {
				deleteFlag = true;
				System.out.println("student deleted");
			}
			conn.close();
			pstmt.close();

		} catch (SQLException e) {
			System.out.println("error while deleting student details");
			e.printStackTrace();
		}

		return deleteFlag;
	}

	/*
	 * purpose:readAll student details
	 * 
	 * @return: list of students
	 */

	public List<Student> getAllStudent() {

		List<Student> studentList = new ArrayList<Student>();
		String query = "SELECT * FROM Students";
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Student student = new Student();
				student.setStudentId(rs.getInt("student_id"));
				student.setStudentName(rs.getString("student_name"));
				student.setStudentAge(rs.getInt("student_age"));
				student.setStudentMark(rs.getDouble("student_mark"));
				student.setStudentStatus(rs.getString("student_status"));
				
				studentList.add(student);
			}
			conn.close();
			pstmt.close();

		} catch (SQLException e) {
			System.out.println("error while reading student details");
			e.printStackTrace();
		}

		return studentList;
	}

	/*
	 * purpose:update student details
	 * 
	 * @return: true if details are updated
	 */
	
	
	public Student getStudentById(int StudentId) {
		Student studentt=null;
		try {
			conn=DBConnection.getConnection();
			pstmt=conn.prepareStatement("SELECT * FROM students WHERE student_id=?");
			pstmt.setInt(1, StudentId);
			rs=pstmt.executeQuery();
			
			if (rs.next()) {
				studentt = new Student();
				studentt.setStudentId(rs.getInt("student_id"));
				studentt.setStudentName(rs.getString("student_name"));
				studentt.setStudentAge(rs.getInt("student_age"));
				studentt.setStudentMark(rs.getDouble("student_mark"));
				studentt.setStudentStatus(rs.getString("student_status"));
				
				
			}
			rs.close();
			conn.close();
			pstmt.close();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return studentt;
	}
	

	
}
