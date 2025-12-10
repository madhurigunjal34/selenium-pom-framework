package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {
	
	WebDriver driver;
	
	
	@FindBy(xpath=" //button[contains(text(),'Add to Cart')]")WebElement addToCart;
	

	public Dashboard(WebDriver basedriver) {
		this.driver=basedriver;
		PageFactory.initElements(driver, this);
	}
	
	public void addMobileToCart(String mobileName) throws Exception {
		driver.findElement(By.xpath("//img[@alt='" + mobileName + "']")).click();

		addToCart.click();

	}
	
	
}
