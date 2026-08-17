package Test.Automation_Testing;


import org.openqa.selenium.edge.EdgeDriver;

public class Fb_login {
	 
	public static void main (String args[]) {
		
		
		EdgeDriver driver=new EdgeDriver ();
		
		driver.get("https://www.facebook.com/");
		
		String expectedurl="www.facebook.com";
		
		String Actualurl=driver.getCurrentUrl();
		
		if(expectedurl.equals(Actualurl))
		{
			
			System.out.println("Fb_login page is matching");
			
		}
		
		else
		{
			System.out.println("Fb login page url is not matching");
		}
		driver.close();
	}

}
