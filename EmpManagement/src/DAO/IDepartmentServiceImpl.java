package DAO;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Exception.DepartmentNotFoundException;
import Model.Department;
import Util.DBConnUtil;
 
public class IDepartmentServiceImpl implements IDepartmentService{
 
	@Override
	public List<Department> getAllDept() {
		// TODO Auto-generated method stub
		List<Department> list =new ArrayList<>();
		String query="Select * from Department";
		try(Connection con=DBConnUtil.getConnection();
		PreparedStatement ps=con.prepareStatement(query))
		{
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
		//list.add(new Department(rs.getInt("deptid"),rs.getString("deptname")));
		int departmentID = rs.getInt("dept_id");
		String departmentName = rs.getString("dept_name");
		System.out.println("ID: " + departmentID + ", Name: " + departmentName);
		}
		}
		catch(Exception e)
		{
		System.out.println(e);
		}
		return list;
 
 
	}

	public Department getDepartmentByID(int deptID) {
		// TODO Auto-generated method stub
		String sql = "SELECT * FROM Department WHERE deptid = ?";
		Department dept = null;
		try(Connection conn = DBConnUtil.getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql)) {
		stmt.setInt(1, deptID);
		ResultSet rs = stmt.executeQuery();
		int departmentID=0;
		String departmentName=null;
		if(rs!=null)
		{
		while(rs.next())
		{
		//list.add(new Department(rs.getInt("deptid"),rs.getString("deptname")));
		departmentID = rs.getInt("deptid");
		 departmentName = rs.getString("deptname");
		System.out.println("ID: " + departmentID + ", Name: " + departmentName);
		}
		}
		if(departmentID != deptID)
		throw new DepartmentNotFoundException("Department with depid: " + deptID + " not found");
		return dept;
		} catch (SQLException e) {
		System.out.println("Error Occurred 2: " + e.getMessage());
		} catch (DepartmentNotFoundException e) {
		System.out.println("Error Occurred : " + e.getMessage());
 
		}
		return dept;
 
	}
}
