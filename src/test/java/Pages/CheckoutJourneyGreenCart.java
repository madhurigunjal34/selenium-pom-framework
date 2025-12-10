package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckoutJourneyGreenCart {
	public WebDriver driver;
	
	@FindBy(css = ".cart-icon")WebElement carticon;
	@FindBy(xpath = "//button[contains(text(),'PROCEED TO CHECKOUT')]") WebElement procced;
	@FindBy(css = ".promoCode")WebElement promocode;
	@FindBy(xpath = "//button[contains(text(),'Apply')]") WebElement apply;
	@FindBy(xpath = "//button[contains(text(),'Place Order')]")WebElement placeorder;
	@FindBy(xpath = "//select")WebElement countrylist;
	@FindBy(css = ".chkAgree")WebElement chkbx;
	@FindBy(xpath = "//button[contains(text(),'Proceed')]")WebElement finalprocced;

	public CheckoutJourneyGreenCart(WebDriver basedriver) {
		this.driver=basedriver;
		PageFactory.initElements(driver, this);
	}

	
	public void checkout(String promo, String country) 
	{
		carticon.click();
		procced.click();
		promocode.sendKeys(promo);
		apply.click();
		placeorder.click();
		
		Select s=new Select(countrylist);
		s.selectByVisibleText(country);
		
		chkbx.click();
		
		finalprocced.click();
	}
	
	
	
}
