package Test.Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class nestediframe {
	public static void main(String [] args) {
		nestedframe();
	}
	 static void nestedframe()
	 {
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://demo.automationtesting.in/Frames.html");
		 
		 
	 }
	 
		
}

