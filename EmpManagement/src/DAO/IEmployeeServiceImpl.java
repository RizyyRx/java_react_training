package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import Model.Employee;
import Util.DBConnUtil;

public class IEmployeeServiceImpl implements IEmployeeService{

	@Override
	public List<Employee> getAllEmp() {
		// TODO Auto-generated method stub
		List<Employee> list =new ArrayList<>();
		String query="Select * from Employee";
		try(Connection con=DBConnUtil.getConnection();
		PreparedStatement ps=con.prepareStatement(query))
		{
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
		//list.add(new Department(rs.getInt("deptid"),rs.getString("deptname")));
		int empId = rs.getInt("emp_id");
		String empName = rs.getString("name");
		Double salary = rs.getDouble("salary");
		int deptId = rs.getInt("dept_id");
		System.out.println("ID: " + empId + ", Name: " + empName + ", salary: " + salary + ", dept ID: "+ deptId);
		}
		}
		catch(Exception e)
		{
		System.out.println(e);
		}
		return list;
 
 
	}
}
