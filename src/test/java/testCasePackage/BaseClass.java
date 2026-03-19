package testCasePackage;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import utilityPackage.ReadConfiguration;

public class BaseClass 
{
	public static WebDriver driver;
	public static Logger log1;

	
		
		ReadConfiguration rc= new ReadConfiguration();
		String url=rc.geturl();
		String brow=rc.getbrowser();
		
		@BeforeTest
		void browserLaunch()
		{
			switch(brow.toLowerCase())
			{
			case"chrome":
				driver=new ChromeDriver();
				driver.manage().window().maximize();
				
				break;
			case"msedge":
				driver=new EdgeDriver();
				break;
			case"firefox":
				driver=new FirefoxDriver();
				break;
				
				default:
					driver=null;
					break;
				
			
			}
		//	driver.get(url);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			log1=LogManager.getLogger("DDTFW");
			
		}
		public void screenShot() throws Exception
		{
			TakesScreenshot ts= (TakesScreenshot)driver;
			File source=ts.getScreenshotAs(OutputType.FILE) ;
			File destination=new File("C:\\Users\\DELL\\eclipse-workspace\\Practiceautomation_DDframework\\Screenshots\\kk122025.png");
			FileUtils.copyFile(source, destination);
		}
		@AfterTest
		public void closeup()
		{
			driver.close();
			driver.quit();
		}
        


}
