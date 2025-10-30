package ORct14;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertEquality {
  @Test
  public void f() {
	  String s1 = "java";
	  String s2 = "Java";
	  
	  //Assert.assertEquals(s1, s2);
	  Assert.assertEquals(s1, s2, "Please check inputs");
	  System.out.println("Ended...");
  }
}
