package TestPackage;

import org.testng.annotations.Parameters;

import org.testng.annotations.Test;



public class MobileApp extends BaseClass
{
   @Parameters({"url"})
	@Test(priority = 1)
	public void addtoCart(String url) throws Exception {
		openUrl(url);
		
		String mobiledata=readDataFromExcel();
		String mobileList[]=mobiledata.split(",");
		
		int mobileListLength=mobileList.length;
		
		for (int i = 0; i < mobileListLength; i++) 
		{
			d1.addMobileToCart(mobileList[i]);
			
			if (i < mobileList.length - 1) 
			{
				c1.continueShopping();
			}
		}
		 c1.proceedToCheckout();
	}
   
	
}
