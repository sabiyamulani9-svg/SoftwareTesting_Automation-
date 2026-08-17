package Test.Automation_Testing;

import org.openqa.selenium.edge.EdgeDriver;

public class InstagramScript {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//System.setProperty("Webdriver.edge.driver","C:\Users\sabiy\eclipse-workspace\Automation_Testing\src\main\java\Test\Automation_Testing\InstagramScript.java");
        EdgeDriver driver=new EdgeDriver();
        
        driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		
		String expected_title="Instagram";
		
		String Actual_title=driver.getTitle(); //Instagram
		
		
		
		if(expected_title.equals(Actual_title))
			
		{
			System.out.println("Title is matched");
			
		}
		else
		{
		   System.out.println("Title is not matched");
		}
		
		driver.close();
		}
		
	}

