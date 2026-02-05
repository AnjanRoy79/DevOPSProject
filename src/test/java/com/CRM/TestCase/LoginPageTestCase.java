
package com.CRM.TestCase;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.Assert;

public class LoginPageTestCase extends BaseClass
{
	
	@BeforeClass
	public void pageSetup()
	{
		hp.getStatusOfLink();
	}
	
  @Test (priority=1)
  public void validateLogin() 
  {
	 String url= lp.doLogin("test@gmail.com","test123");
	 Assert.assertTrue(url.contains("customers"),"Test Fail:Login Fail");
	 System.out.println("Test Pass: Login Completed!");
  }
  @Test (priority=2)
  public void logout() 
  {
	  lp.doLogout();
	  System.out.println("Test Pass: Logout Completed!");
  }
}
