package curahealthcaredetailslogin;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import automation_cura_health_care.Login;


public class loginthedetails {

	
	public	static	String	url;
	public	static String	browser;
	public static String username;
	public static 	String 	Password;

	public static void main(String[] args) throws IOException {

		WebDriver driver = null;

		try 
		{

			Login pfile = new Login();

			browser = pfile.givenpropertydata("browser");
			url = pfile.givenpropertydata("url");
			username = pfile.givenpropertydata("username");
			Password = pfile.givenpropertydata("Password");

			switch(browser.toLowerCase()) {

			case "chrome":
				driver = new ChromeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;

			default:
				throw new Exception("The Browser is not proper");


			}

			driver.get(url);

			driver.manage().window().maximize();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

			driver.findElement(By.xpath("//input[@id='txt-username']")).sendKeys(username);

			driver.findElement(By.xpath("//input[@id='password']")).sendKeys(Password);

			driver.findElement(By.xpath("//input[@id='login-button']")).click();

			//WebDriver driver1 = new ChromeDriver();

		} 
		catch (Exception e) {
			e.printStackTrace();
		}



	
	}	
}
