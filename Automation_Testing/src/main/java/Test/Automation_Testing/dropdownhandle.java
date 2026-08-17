package Test.Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownhandle {
	
	public static void main(String[] args) {
		dropdownhandle o=new dropdownhandle();
		o.test();
		
	}
      
	void test()
	{
		EdgeDriver driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement country=driver.findElement(By.id("country"));
		
		//for handling the dropdown
		Select sel=new Select(country);
		
	}
}
