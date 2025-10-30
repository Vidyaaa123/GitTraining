package Oct17;

import org.testng.annotations.Test;

public class ParallelDemo 
{
	@Test(groups= {"function"})
	public void A()
	{
		int tid = (int) Thread.currentThread().getId();
		System.out.println("A..."+tid);
	}
	@Test(groups= {"function","regression"})
	public void B()
	{
		int tid = (int) Thread.currentThread().getId();
		System.out.println("B..."+tid);
	}
	@Test
	public void C()
	{
		int tid = (int) Thread.currentThread().getId();
		System.out.println("C..."+tid);
	}
	@Test(groups= {"function","regression"})
	public void D()
	{
		int tid = (int) Thread.currentThread().getId();
		System.out.println("D..."+tid);
	}
	@Test(groups= {"smoke"})
	public void E()
	{
		int tid = (int) Thread.currentThread().getId();
		System.out.println("E..."+tid);
	}
	@Test(groups= {"regression"})
	public void F()
	{
		int tid = (int) Thread.currentThread().getId();
		System.out.println("F..."+tid);
	}
}
