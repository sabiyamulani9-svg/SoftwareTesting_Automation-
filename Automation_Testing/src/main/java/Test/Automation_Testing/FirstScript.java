package Test.Automation_Testing;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;


public class FirstScript {

	public static void main(String[] args) throws InterruptedException {
		
		//configuration of webdriver 
		
  //System.setProperty("webdriver.edge.driver", "C:\\Users\\utkar\\eclipse-workspace\\Automation_Testing\\driverresources\\msedgedriver.exe");
   
  //browser launch //initialize the edgedriver
  
     WebDriver driver=new EdgeDriver();
     driver.manage().window().maximize(); //maximize screen
     
     driver.get("https://www.fortunecloudindia.com/"); //launch webapp
    System.out.println("Title of fct is:" +driver.getTitle());
    Thread.sleep(1000);
    
    driver.navigate().to("https://chatgpt.com/"); 
    driver.close();
	}
}