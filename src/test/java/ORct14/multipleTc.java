package ORct14;

import org.testng.Assert;
import org.testng.annotations.Test;

public class multipleTc {
  @Test(priority=1)
  public void login() 
  {
	  Assert.assertEquals("aaa", "aaa");
	  System.out.println("Logged in");
  }
  @Test(priority=2, dependsOnMethods= {"login"})
  public void Search() 
  {
	  Assert.assertEquals("333", "bbb");
	  System.out.println("Searched");
  }
  @Test(priority=3, dependsOnMethods= {"Search","login"}, alwaysRun=true)
  public void logout() 
  {
	  Assert.assertEquals("aaa", "aaa");
	  System.out.println("Logged out");
  }
}
