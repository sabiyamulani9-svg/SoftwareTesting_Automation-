package Test.Automation_Testing;

import org.testng.annotations.Test;

public class priorityintesting {
	
	@Test(priority=0)
	void show()
	{
		System.out.println("show method run");
	}
     
	@Test(priority=2)
	void diplay()
	{
		System.out.println("display method run");
	}
	@Test(priority=3)
	void add()
	{
		System.out.println("add method run");
	}
}
