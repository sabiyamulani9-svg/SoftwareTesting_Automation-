package Test.Automation_Testing;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotations {
	
	@Test
	void test()
	{
		System.out.println("test run");
		}
	
	@AfterTest
	void Aftertest()
	{
		System.out.println("after test run");
	}
	
	@BeforeTest
	void Beforetest()
	{
		System.out.println("before test run");
	}
}
	
