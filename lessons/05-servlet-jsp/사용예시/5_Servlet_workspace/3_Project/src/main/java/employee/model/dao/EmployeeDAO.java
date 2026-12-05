package employee.model.dao;

import static common.JDBCTemplate.close;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import employee.model.vo.Employee;

public class EmployeeDAO {

	public Employee login(Connection conn, Employee e) {
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		Employee loginUser = null;
		String query = "select * from v_selectemp where empno = ? and pwd = ? and status = 'Y'";
		
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, e.getEmpNo());
			pstmt.setString(2, e.getPwd());
			rset = pstmt.executeQuery();
			if(rset.next()) {
				loginUser = new Employee(rset.getInt("empno"),
										 rset.getString("pwd"),
										 rset.getString("ename"),
										 rset.getString("job"),
										 rset.getInt("mgr_no"),
										 rset.getString("mgr"),
										 rset.getDate("hireDate"),
										 rset.getInt("sal"),
										 rset.getInt("comm"),
										 rset.getInt("deptno"),
										 rset.getString("dname"),
										 rset.getString("is_admin"),
										 rset.getString("status"));
			}
		} catch (SQLException e1) {
			e1.printStackTrace();
		} finally {
			close(rset);
			close(pstmt);
		}
		return loginUser;
	}

	public int updateEmployee(Connection conn, Employee e) {
		String query = "update emp set pwd=?, ename=?,job=?,sal=?,comm=?,deptNo=? where empno=?";
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			pstmt= conn.prepareStatement(query);
			pstmt.setString(1, e.getPwd());
			pstmt.setString(2, e.getEmpName());
			pstmt.setString(3, e.getJob());
			pstmt.setInt(4, e.getSal());
			pstmt.setInt(5, e.getComm());
			pstmt.setInt(6, e.getDeptNo());
			pstmt.setInt(7, e.getEmpNo());
			
			result = pstmt.executeUpdate();
		} catch (SQLException e1) {
			e1.printStackTrace();
		} 
		return result;
	}

	public ArrayList<Employee> selectAll(Connection conn) {
		Statement stmt = null;
		ResultSet rset = null;
		ArrayList<Employee> list = new ArrayList<Employee>();
		String query = "select * from v_selectemp";
		try {
			stmt = conn.createStatement();
			rset = stmt.executeQuery(query);
			while(rset.next()) {
				list.add(new Employee(rset.getInt("empno"),
						 rset.getString("pwd"),
						 rset.getString("ename"),
						 rset.getString("job"),
						 rset.getInt("mgr_no"),
						 rset.getString("mgr"),
						 rset.getDate("hireDate"),
						 rset.getInt("sal"),
						 rset.getInt("comm"),
						 rset.getInt("deptno"),
						 rset.getString("dname"),
						 rset.getString("is_admin"),
						 rset.getString("status")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			close(rset);
			close(stmt);
		}
		
		
		return list;
	}

	public int insertEmployee(Connection conn, Employee e) {
		PreparedStatement pstmt = null;
		int result = 0;
		try {
			String query = "insert into emp values(?,?,?,"+ e.getMgrNo() + ",sysdate,?,?,?,default,?,default)";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, e.getEmpNo());
			pstmt.setString(2, e.getEmpName());
			pstmt.setString(3, e.getJob());
			pstmt.setInt(4, e.getSal());
			pstmt.setInt(5, e.getComm());
			pstmt.setInt(6, e.getDeptNo());
			pstmt.setString(7, e.getIsAdmin());
			
			result = pstmt.executeUpdate();
		} catch (SQLException e1) {
			e1.printStackTrace();
		} finally {
			close(pstmt);
		}
		
		
		return result;
	}

	public int checkEmployee(Connection conn, int inputId) {
		String query = "select count(*) from emp where empno = ?";
		int result = 0;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, inputId);
			rset = pstmt.executeQuery();
			if(rset.next()) {
				result = rset.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			close(rset);
			close(pstmt);
		}
		
		
		
		
		
		return result;
	}

	public int updateState(Connection conn, int id, String col, String value) {
		String query = "update emp set " + col + "=? where empno =?";
		int result = 0;
		PreparedStatement pstmt = null;
		
		
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, value);
			pstmt.setInt(2, id);
			result = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			close(pstmt);
		}
		
		return result;
	}

	
	
	
	
	
	
	
}
