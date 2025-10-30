import org.testng.annotations.Test;s

public class ValidationDemo {
  @Test
  public void f() 
  {
	  String s1 = "java";
	  String s2 = "Java";
	  if(s1.equals(s2))
	  {
		  System.out.println("Valid...");
	  }
	  else
	  {
		  System.out.println("Invalid..");
	  }
	  System.out.println("Ended..");
  }
}
