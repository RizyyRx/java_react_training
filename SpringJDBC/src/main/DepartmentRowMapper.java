package main;
 
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
 
 
public class DepartmentRowMapper implements RowMapper<Department> {
	public Department mapRow(ResultSet rs, int rowNum) throws SQLException {
		Department dept = new Department();
		dept.setDeptId(rs.getInt("dept_id"));
		dept.setDeptName(rs.getString("dept_name"));
		dept.setLocation(rs.getString("location"));
		return dept;
	}
	
}
