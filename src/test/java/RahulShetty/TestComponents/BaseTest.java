package RahulShetty.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import RahulShetty.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingpage;
	public WebDriver initializeDriver() throws IOException {
		Properties prop=new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\RahulShetty\\resources\\GlobalData.properties");
		prop.load(fis);
		String browserName=System.getProperty("browser")!= null ?  System.getProperty("browser"):prop.getProperty("browser");
		//prop.getProperty("browser");
		if (browserName.contains("chrome")) {
			ChromeOptions options=new ChromeOptions();
		WebDriverManager.chromedriver().setup();
		if(browserName.contains("headless")) {
		options.addArguments("headless");
		}
			//System.setProperty("webdriver.chrome.driver","D:\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver(options);
		driver.manage().window().setSize(new Dimension(1440,900));//full screen running
		}
		else if (browserName.equalsIgnoreCase("firefox")) {
			 //WebDriverManager.firefoxdriver().setup();
		        //driver = new FirefoxDriver();
			 //System.setProperty("webdriver.gecko.driver", "D:\\geckodriver-v0.34.0-win-aarch64\\geckodriver.exe");
			System.setProperty("webdriver.gecko.driver", "D:\\geckodriver-v0.34.0-win64\\geckodriver.exe");

			    driver = new FirefoxDriver();
			}
		else if (browserName.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
	        driver = new EdgeDriver();
			}

			else {
		        throw new RuntimeException("Invalid browser name in GlobalData.properties: " + browserName);
		    }
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+"//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports//" + testCaseName + ".png";
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException {
		driver=initializeDriver();
		landingpage=new LandingPage(driver);
		landingpage.goTo();
		return landingpage;
		
	}
	public List<HashMap<String, String>> getJsondataToMap(String FilePath) throws IOException {
		//reads json to string
		String jsonContent=FileUtils.readFileToString(new File(FilePath) );//string to HashMap need to add dependencies called Jackson databind
		
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
	});
		//{map,map1}
		return data;
	}

	@AfterMethod(alwaysRun=true)
	public void taerDown() {
		driver.close();
	}

}
