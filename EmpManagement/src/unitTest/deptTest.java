package unitTest;
 
import org.junit.Assert;
import org.junit.Test;
 
import Model.Department;
 
public class deptTest {
	@Test
	public void testDept() {
		Department obj=new Department();
		int id=obj.getDeptId();
		Assert.assertNotNull(id);
	}
}