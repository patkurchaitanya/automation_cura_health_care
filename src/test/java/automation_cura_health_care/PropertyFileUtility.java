package automation_cura_health_care;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {

	public Properties property = new Properties();
	
	public String giveProperty(String key)
	{
		try
		{
			FileInputStream fis = new FileInputStream("./src/test/resources/commonData/curahealthcare.properties");
			
			property.load(fis);
			
			
			return property.getProperty(key);
		}
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		
		return null;
	}
	
	public void storeProperty(String key, String value)
	{
		try
		{
			FileOutputStream fos = new FileOutputStream("./src/test/resources/commonData/curahealthcare.properties");

			property.setProperty(key, value);
			
			property.store(fos, key+" ~ Key & "+value+" ~ Value is added to Property File");
			
			fos.close();
		} 
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		
	}
	
	
}
