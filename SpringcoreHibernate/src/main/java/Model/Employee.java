package Model;

import javax.persistence.*;

@Entity // means it is going to be a table
public class Employee {

	@Id //means it is a primary key
	private int id;
	private String name;
	private String location;
	
	@ManyToOne
	private Department depart;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Department getDepart() {
		return depart;
	}
	public void setDepart(Department depart) {
		this.depart = depart;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", location=" + location + ", department=" + depart + "]";
	}

}
