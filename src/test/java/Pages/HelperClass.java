package Pages;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HelperClass {
	public WebDriver driver;

	public HelperClass(WebDriver baseclassdriver) {
		this.driver=baseclassdriver;
	}
	
	public  WebElement waitForEle(WebElement temp) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOf(temp));
		
	}
	
	public WebElement waitForEleBy(By temp)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(temp));
	}

}
