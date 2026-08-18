package Test.Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class window_handle {
	ChromeDriver driver;
	
	public static void main(String[] args) {
		window_handle o=new window_handle();
		
		o.calculator();

	}

	void calculator() 
	{
	    driver=new ChromeDriver();
	    driver.manage().window().maximize();
		driver.get("https://www.calculator.net/basic-calculator.html");
		
	}
	
	
	}




