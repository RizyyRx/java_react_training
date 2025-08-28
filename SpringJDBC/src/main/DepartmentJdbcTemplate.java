package main;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;

public class DepartmentJdbcTemplate {

	private JdbcTemplate jdbcTemplate;
	private DataSource dataSource;
	
	public void setDataSource(DataSource dataSource) {
		this.dataSource = dataSource;
		this.jdbcTemplate = new JdbcTemplate(dataSource);
	}
	
	public List<Department> getAllDepartments(){
		String sql = "SELECT * FROM department";
		List<Department> dept =  jdbcTemplate.query(sql,new DepartmentRowMapper());
        return  dept;

	}
	
}
