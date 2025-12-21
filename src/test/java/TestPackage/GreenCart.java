package TestPackage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class GreenCart extends BaseClass{
	

	@Parameters({"url","promo","country"})
	@Test
	public void checkOut(String site,String promocode,String Mycountry) throws Exception 
	{
		
		openUrl(site);
		
		String vegList=excelDataRead();
		String veg[]=vegList.split(",");
		
		for(String temp:veg) {
			d.addToCart(temp);
		}
		
		c.checkout(promocode,Mycountry);
		
	}
}
