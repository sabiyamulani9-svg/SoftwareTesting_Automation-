package Test.Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class ArithmeticOperations {
  
	EdgeDriver driver;
	
	void launch()
	{
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.calculator.net/");
		
	}
	
	void Addition()
	{
		driver.findElement(By.xpath("//span[@onclick=\"r(5)\"]")).click();
		driver.findElement(By.xpath("//span[@onclick=\"r(3)\"]")).click();
		driver.findElement(By.xpath("//span[@onclick=\"r('+')\"]")).click();
		driver.findElement(By.xpath("//span[@spanonclick=\"r(3)\"]")).click();
		driver.findElement(By.xpath("//span"))
	}
}
