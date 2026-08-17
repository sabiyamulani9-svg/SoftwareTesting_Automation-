package Test.Automation_Testing;

import org.openqa.selenium.edge.EdgeDriver;

public class testscript {

	public static void main(String[] args) {
		testscript dp=new testscript();
		dp.script();
		
	}
		
		
	
	void script() 
	{
		//browser launch
		EdgeDriver driver=new EdgeDriver();
		driver.manage().window().maximize(); //maximize screen
		driver.get("https://www.fortunecloudindia.com/");   //launch webapp
		System.out.println("Title of fct is:"+driver.getTitle());
		
		
		driver.navigate().to("https://chatgpt.com/");  //navigate to another website
		System.out.println("Url of chatgpt is:"+driver.getCurrentUrl());
		driver.navigate().back();  //used to navigate back
		driver.navigate().forward(); //used to navigate forword
		driver.close(); //used to close current browser window
	
	}
}