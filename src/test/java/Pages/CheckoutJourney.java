package Pages;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutJourney 
{
WebDriver driver;
	
	

	@FindBy(xpath="//a[contains(text(),'Continue Shopping')]")WebElement continueShopping;
	@FindBy(xpath="//a[contains(text(),'Proceed to Payment')]")WebElement proceedtoPayment;
	@FindBy(id="card")WebElement card;
	@FindBy(id="expiry")WebElement expiryDate;
	@FindBy(id="cvc")WebElement cvcNumber;
	@FindBy(id="name")WebElement nameData;
	@FindBy(xpath="//button[contains(text(),'Pay')]")WebElement payButton;
	
	
	public CheckoutJourney(WebDriver basedriver) {
		this.driver=basedriver;
		PageFactory.initElements(driver, this);
	}

	public void continueShopping() {

		continueShopping.click();

	}

	public void proceedToCheckout() throws Exception 
	{
		
		proceedtoPayment.click();
		
		FileInputStream fis=new FileInputStream("./Data/paymentdetails.properties");
		Properties p=new Properties();
		p.load(fis);
		String cardnumber=p.getProperty("cardNumber");
		String expiry=p.getProperty("expiry");
		String cvc=p.getProperty("cvc");
		String name=p.getProperty("name");

		card.sendKeys(cardnumber);
		expiryDate.sendKeys(expiry);
		cvcNumber.sendKeys(cvc);
		nameData.sendKeys(name);
		payButton.click();

	}

}
