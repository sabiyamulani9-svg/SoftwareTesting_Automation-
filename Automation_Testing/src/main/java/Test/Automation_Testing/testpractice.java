package Test.Automation_Testing;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;

public class testpractice {
	public static void main(String[] args) {
		testpractice o=new testpractice();   //create object
		o.test();   //call 
		
	}
	
	void test()
	{
		EdgeDriver driver=new EdgeDriver(); // Browser launch
		driver.get("https://practicetestautomation.com/practice-test-login/");   //launch web app
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Student");  //find element
		driver.findElement(By.id("password")).sendKeys("password123");  
		driver.findElement(By.id("submit")).click();   //click  button
		driver.close();  //close browser
		
	}

}
