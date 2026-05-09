package day5;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	@Test(priority=2, enabled = true)
	public void createContact()
	{
		Reporter.log("Contact created successfully", true);
	}
	
	@Test(priority=1, enabled = true, dependsOnMethods = "createContact")
	public void deleteContact()
	{
		Reporter.log("Contact deleted successfully", true);
	}
	
	@Test(priority=3, enabled = true, dependsOnMethods = "deleteContact")
	public void updateContact()
	{
		Reporter.log("Contact updated successfully", true);
	}

}
