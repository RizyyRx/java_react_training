package Model;


import java.util.List;

import javax.persistence.*;


@Entity
	public class Department {
	
		@Id
	    private int deptId;
		
	    private String deptName;

		@OneToMany(mappedBy = "depart")
	    private List<Employee> emp;
		
	    public List<Employee> getEmp() {
			return emp;
		}

		public void setEmp(List<Employee> emp) {
			this.emp = emp;
		}


	    public int getDeptid() {
	        return deptId;
	    }

	    public void setDeptid(int deptId) {
	        this.deptId = deptId;
	    }

	    public String getDeptname() {
	        return deptName;
	    }

	    public void setDeptname(String deptname) {
	        this.deptName = deptname;
	    }

	    @Override
	    public String toString() {
	        return "Department{" +
	                "deptid=" + deptId +
	                ", deptname='" + deptName + '\'' +
	                '}';
	    }

	}
