package Oct17;

import org.testng.annotations.Test;

public class GroupsDemo 
{
	@Test(groups= {"function"})
	public void A()
	{
		System.out.println("A...");
	}
	@Test(groups= {"function","regression"})
	public void B()
	{
		System.out.println("B...");
	}
	@Test
	public void C()
	{
		System.out.println("C...");
	}
	@Test(groups= {"function","regression"})
	public void D()
	{
		System.out.println("D...");
	}
	@Test(groups= {"smoke"})
	public void E()
	{
		System.out.println("E...");
	}
	@Test(groups= {"regression"})
	public void F()
	{
		System.out.println("F...");
	}
}
