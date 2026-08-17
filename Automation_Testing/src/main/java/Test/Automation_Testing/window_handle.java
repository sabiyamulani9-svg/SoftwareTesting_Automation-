package Test.Automation_Testing;

public class window_handle {
	
	public static void main(String [] args) {
		
		
	}
	
	void launch()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/")
	}
	
	void tab()
	{
		driver.switchTo().neWWindow(WindowType.TAB)
	}

}

package Test.Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class test_login {
	public static void main(String[] args) {
		
		test_login o=new test_login();
		o.calculator();
		
	}
	void calculator() 
	{
	ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.calculator.net/basic-calculator.html");
		driver.manage().window().maximize();
		
	void Addition()
	{
	ChromeDriver driver=new ChromeDriver();
		driver.findElement(By.id("num1")).sendKeys("10");
		driver.findElement(By.id("num2")).sendKeys("20");
		driver.findElement(By.id("add")).click();
	}
