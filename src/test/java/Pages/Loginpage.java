package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage
{
	WebDriver driver;
	@FindBy(css="#user-name") WebElement userelemnt;
	@FindBy(css="#password") WebElement passelement;
	@FindBy(css="#login-button") WebElement loginelement;
	
	public Loginpage(WebDriver basedriver) {
		this.driver = basedriver;
		PageFactory.initElements(driver, this);
	}

	public void loginTest(String user, String pass)
	{
		userelemnt.sendKeys(user);
		passelement.sendKeys(pass);
		loginelement.click();
	}

}
