package Pages;

import java.time.Duration;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardGreencart extends HelperClass {

	public WebDriver driver;
	@FindBy(xpath="//input[@type='search']")WebElement search;
	@FindBy(xpath="//button[contains(text(),'ADD TO CART')]")WebElement addtocart;
	
	//using wait
	//By addtocart=By.xpath("//button[contains(text(),'ADD TO CART')]");
	
	public DashboardGreencart(WebDriver baseclassdriver) {
		super(baseclassdriver);
		this.driver=baseclassdriver;
		PageFactory.initElements(driver, this);
	}


	public void addToCart(String veg) throws Exception {
      // waitForEle(search);
		waitForEle(search).sendKeys(veg);
	waitForEle(addtocart).click();
        search.clear();

	}
}
