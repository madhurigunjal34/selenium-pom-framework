package TestPackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.google.common.io.Files;

import Pages.CheckoutJourney;
import Pages.CheckoutJourneyGreenCart;
import Pages.Dashboard;
import Pages.DashboardGreencart;
import Pages.Loginpage;


public class BaseClass
{
	public WebDriver driver;
	public DashboardGreencart d;
	public CheckoutJourneyGreenCart c;
	public Dashboard d1;
	public CheckoutJourney c1;
	public Loginpage l;
	 
	@BeforeTest
	public void launch() throws Exception {
		FileInputStream fis = new FileInputStream("./Data/configuration.properties");
		Properties p = new Properties();
		p.load(fis);
		//String browser = p.getProperty("browser");
		String browser = System.getProperty("browser") != null ? System.getProperty("browser")
				: p.getProperty("browser");	
		String env = p.getProperty("env");
		
		if(browser.equalsIgnoreCase("chrome")) 
		{
			ChromeOptions op=new ChromeOptions();
			op.addArguments("--incognito");
			if(env.equalsIgnoreCase("local")) {
				if(browser.contains("headless"))
				{
					op.addArguments("headless");
				}
				driver= new ChromeDriver(op);
			}
			
			if(env.equalsIgnoreCase("remote")) 
			{
				URL url=new URL("http://localhost:4444/wd/hub");
				op.setCapability("browserName", browser);
				op.getBrowserVersion();
				driver=new RemoteWebDriver(url,op);
			}
		}
		
		if(browser.equalsIgnoreCase("MicrosoftEdge")) 
		{
			EdgeOptions op=new EdgeOptions();
			op.addArguments("-inprivate");
			if(env.equalsIgnoreCase("local")) {
				if(browser.contains("headless"))
				{
					op.addArguments("headless");
				}
				driver= new EdgeDriver(op);
			}
			
			if (env.equalsIgnoreCase("remote")) {
				URL url = new URL("http://localhost:4444/wd/hub");
				op.setCapability("browserName", browser);
				op.getBrowserVersion();
				driver = new RemoteWebDriver(url, op);

			}
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//objectcreation

		d = new DashboardGreencart(driver);
		c = new CheckoutJourneyGreenCart(driver);
        l=new Loginpage(driver);
		d1 = new Dashboard(driver);
		c1 = new CheckoutJourney(driver);

	}
	
	public void openUrl(String url) {
		driver.get(url);
	}
	
	public String excelDataRead() throws Exception {
		FileInputStream fis =new FileInputStream("./Data/vegetable.xlsx");
		XSSFWorkbook wb= new XSSFWorkbook(fis);
		XSSFSheet sh=wb.getSheetAt(0);
		int rowCount=sh.getLastRowNum();
		
		String vegList="";
		
		for(int i=0;i<rowCount;i++)
		{
			XSSFRow row=sh.getRow(i+1);
			XSSFCell cell=row.getCell(0);
			String veg=cell.getStringCellValue();
			
			vegList=vegList+veg+",";
			
		}
		wb.close(); // Close resource properly
        fis.close();

        return vegList;
	}
	
	public String readDataFromExcel() throws Exception {
		FileInputStream fis = new FileInputStream("./Data/mobileapp.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheetAt(0);
		int rowCount = sh.getLastRowNum();

		String mobileList = "";
		for (int i = 0; i < rowCount; i++) 
		{
			XSSFRow row = sh.getRow(i + 1);
			XSSFCell cell = row.getCell(0);
			String mobile = cell.getStringCellValue();
			mobileList = mobileList + mobile + ",";
		}

		return mobileList;
	}
	
	@DataProvider(name="excel")
	public Object[][] excelData() throws Exception {
		FileInputStream fis=new FileInputStream("./Data/login.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sh=wb.getSheetAt(0);
		int rowCount=sh.getLastRowNum();
		
		XSSFRow row=sh.getRow(0);
		int cellCount=row.getLastCellNum();
		
		Object obj [][]=new Object[rowCount][cellCount];
		
		for(int i=0;i<rowCount;i++)
		{
			row=sh.getRow(i+1);
			for(int j=0;j<cellCount;j++) 
			{
				XSSFCell cell=row.getCell(j);
				obj[i][j]=cell.getStringCellValue();
			}
		}
		return obj;
	}
	
	public File screenshot(WebDriver driverlisten,String testname) throws Exception 
	{
		 String date = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
		TakesScreenshot tc=(TakesScreenshot)driver;
		File src=tc.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshot/"+testname+""+date+".png");
		Files.copy(src, dest);
		return dest;
		
	}
	
	public ExtentReports extentReportObj() {
		ExtentSparkReporter reporter=new ExtentSparkReporter("./Report/testreport.html");
		ExtentReports extentreport=new ExtentReports();
		extentreport.attachReporter(reporter);
		return extentreport;
		
	}
	
	@AfterTest
	public void terminate() {
		driver.quit();
	}

}
