package TestPackage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class LoginSauceDemo extends BaseClass
{

	@Test(dataProvider = "excel")
	public void login(String user, String pass) 
	{
		openUrl("https://www.saucedemo.com/");
		l.loginTest(user, pass);
	}
}
