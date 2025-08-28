package Main;
 
import java.util.Scanner;
 
import DAO.IDepartmentServiceImpl;
import DAO.IEmployeeServiceImpl;
 
public class EmployeeManagement {
 
	public static void main(String[] args) {
		System.out.println("Enter choice for what you want to do:");
		System.out.println("1. Create a new Department");
		System.out.println("2. Get a Department by deptid");
		System.out.println("3. Get all Departments");
		System.out.println("4. Update a Department");
		System.out.println("5. Delete a Department by id");
		System.out.println("6. Get all Emp");
		
		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();
		switch (choice){
		case 1:
		break;
	
		case 2:
			fetchDeptByID();
		case 3:
			fetchAllDepartments(); // static method call
		break;
		
		case 6:
			fetchAllEmployees();
			break;
		
		default:
			System.out.println("Invalid choice");
		}
		
		}
 
	private static void fetchAllDepartments() {
		// TODO Auto-generated method stub
		IDepartmentServiceImpl obj=new IDepartmentServiceImpl();
		obj.getAllDept();
	}
	
	private static void fetchAllEmployees() {
		IEmployeeServiceImpl obj = new IEmployeeServiceImpl();
		obj.getAllEmp();
	}
	
	private static void fetchDeptByID() {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the dept id:");
		int deptId=sc.nextInt();
		IDepartmentServiceImpl obj=new IDepartmentServiceImpl();
		obj.getDepartmentByID(deptId);
		
	}
}
 
