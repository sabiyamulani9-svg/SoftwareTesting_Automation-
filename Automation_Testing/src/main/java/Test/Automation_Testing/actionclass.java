package Test.Automation_Testing;

import org.openqa.selenium.chrome.ChromeDriver;

public class actionclass {

	
	
	public static void main(String[] args)
	{
		actionclass ob=new actionclass();
		ob.mousehover();
	}
	void mousehover()
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	
}
