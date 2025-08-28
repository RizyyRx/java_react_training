package Exception;
 
public class DepartmentNotFoundException extends Exception{
 
	public DepartmentNotFoundException ()
	{
		super("Department not found.");
	}
	public DepartmentNotFoundException (String msg) {
		super(msg);
	}
}