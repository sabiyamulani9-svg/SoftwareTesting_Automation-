package Test.Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class TestLoginPractice {
	
	public static void main(String[] args) {
		
		TestLoginPractice o=new TestLoginPractice();
		o.invalidtest();
		
	} 
	
	void invalidtest()
	{
		
		EdgeDriver driver=new EdgeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		//id
		driver.findElement(By.id("email")).sendKeys("krutika@gmail.com");
		//name
		driver.findElement(By.name("pass")).sendKeys("krutika@123");
		//tagname
		driver.findElement(By.tagName("button")).click();
		
		
	}

}
