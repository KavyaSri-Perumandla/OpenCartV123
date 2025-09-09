package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class  BaseClass {
	
public static WebDriver driver;

public static Logger logger; //Log4j
public Properties p;
	
	@BeforeClass(groups= {"sanity", "Regression","Master"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException
	{
		
		//Loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.Properties");
		p=new Properties();
		p.load(file);
		logger=LogManager.getLogger(this.getClass()); // log4j2 code
		
		switch(br.toLowerCase())
		{
		case "chrome" : 		driver=new ChromeDriver();break;
		case "edge" : 		driver=new EdgeDriver();break;
		case "firefox" : 		driver=new FirefoxDriver();break;
		default:System.out.println("Invalid browser");return;
		
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.get("https://tutorialsninja.com/demo/index.php?");
		driver.get(p.getProperty("appurl")); //reading url from properties file
		driver.manage().window().maximize();
		
	}

	@AfterClass(groups= {"sanity", "Regression","Master"})
     public void TearDown()
	{
		driver.quit();
	}

	public String randomeString()
	{
		String generatedstring = RandomStringUtils.randomAlphabetic(5);
		return generatedstring;
		
	}
	public String randomenumber()
	{
		String generatednumber = RandomStringUtils.randomNumeric(5);
		return generatednumber;
	}
	public String randomealphanumeric()
	{
		String generatedstring = RandomStringUtils.randomAlphabetic(5);
		String generatednumber = RandomStringUtils.randomNumeric(5);

		return (generatedstring+"@"+generatednumber);
	}
	
public String captureScreen(String tname) throws IOException  {
    	
    	String timeStamp=new SimpleDateFormat("yyyymmddhhmmss").format(new Date());
    	
    	TakesScreenshot takeScreenshot=(TakesScreenshot) driver;
    	File sourceFile = takeScreenshot.getScreenshotAs(OutputType.FILE);
    	
    	String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+ tname + "_" +timeStamp +".png";
    	File targetFile=new File(targetFilePath);
    	
    	sourceFile.renameTo(targetFile);
    	
    	return targetFilePath;
    	
    	
    	
    }
 

}
