package automation_cura_health_care;

import org.openqa.selenium.By;
import com.Utility.WebDriverUtility;


public class Login 
{
	public static String url;
	public static String browser;
	public static String userName;
	public static String password;
	

	public static void main(String[] args)
	{
		try
		{
			PropertyFileUtility property = new PropertyFileUtility();
			
			WebDriverUtility driver = new WebDriverUtility();
			
			browser = property.giveProperty("browser");
			url = property.giveProperty("url");


			driver.openBrowser(browser);
			driver.openUrl(url);
			
			driver.getDriver().findElement(By.xpath("//a[@id='btn-make-appointment']"))
			      .click();
			
			userName= driver.getDriver().findElement(By.xpath("(//input[@placeholder='Username'])[1]"))
			      .getDomAttribute("value");
			
			password= driver.getDriver().findElement(By.xpath("(//input[@placeholder='Password'])[1]"))
					        .getDomAttribute("value");
			
			property.storeProperty("userName", userName);
			property.storeProperty("password", password);
			
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		
		
		
		
	}


	public String givenpropertydata(String string) {
		// TODO Auto-generated method stub
		return null;
	}


//	public String givenpropertydata(String string) {
//		// TODO Auto-generated method stub
//		return null;
	
}
