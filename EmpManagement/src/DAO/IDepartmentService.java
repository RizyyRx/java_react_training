package DAO;

import java.util.List;
import Model.Department;

public interface IDepartmentService {

	public List<Department> getAllDept();
	
	public Department getDepartmentByID( int deptID);
}
