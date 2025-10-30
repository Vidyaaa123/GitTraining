package ORct14;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Softasert {
  @Test
  public void f() {
	  String s1 = "java";
	  String s2 = "java";
	  
	  //Assert.assertEquals(s1, s2);
	  
	 SoftAssert soft = new SoftAssert();
	  soft.assertEquals(s1,s2,"Please check the inputs...");
	 
	  System.out.println("Ended...");
	  //soft.assertAll();
	  Assert.assertFalse(2==2,"Check the condition....");
	  Assert.assertTrue(4==5);
	  
  }
}
