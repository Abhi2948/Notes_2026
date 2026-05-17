//package abhishekpateriya.TestComponents;
//
//import org.testng.annotations.AfterMethod;
//import java.time.Duration;
//import org.testng.annotations.AfterMethod;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Properties;
//
//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.Dimension;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import abhishekpateriya.pageobjects.LandingPage;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.edge.EdgeOptions;
//
//public class BaseTest {
//	public WebDriver driver;
//	public LandingPage landingPage;
//
//	public WebDriver initializeDriver() throws IOException {
//
//		Properties prop = new Properties();
//		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
//				+ "\\src\\main\\java\\abhishekpateriya\\resources\\GlobalData.properties");
//
//		prop.load(fis);
//		String browserName = prop.getProperty("browser");
//		if (browserName.equalsIgnoreCase("edge")) {
//			WebDriverManager.edgedriver().setup();
//
//			driver = new EdgeDriver();
//
//		} else if (browserName.equalsIgnoreCase("firefox")) {
//
//		} else if (browserName.equalsIgnoreCase("chrome")) {
//			System.setProperty("webdriver.chrome.driver", "chrome.exe");
//			driver = new ChromeDriver();
//		}
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.manage().window().maximize();
//		return driver;
//	}
//
//	@BeforeMethod(alwaysRun = true)
//	public LandingPage launchApplication() throws IOException {
//
//		driver = initializeDriver();
//		landingPage = new LandingPage(driver);
//		landingPage.goTo();
//		return landingPage;
//
//	}
//
////@AfterMethod
//	@AfterMethod(alwaysRun = true)
//
//	public void tearDown() {
//		driver.quit();
//	}
//	
//	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
//	{
//		//read json to string
//	String jsonContent = 	FileUtils.readFileToString(new File(filePath), 
//			StandardCharsets.UTF_8);
//	
//	//String to HashMap- Jackson Databind
//	
//	ObjectMapper mapper = new ObjectMapper();
//	  List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
//      });
//	  return data;
//	
//	//{map, map}
//
//	}
//	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
//	{
//		TakesScreenshot ts = (TakesScreenshot)driver;
//		File source = ts.getScreenshotAs(OutputType.FILE);
//		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
//		FileUtils.copyFile(source, file);
//		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
//		
//		
//	}
//}
//================================================================================================================
package abhishekpateriya.TestComponents;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.openqa.selenium.Dimension;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import abhishekpateriya.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    public WebDriver driver;
    public LandingPage landingPage;

    public WebDriver initializeDriver() throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
                + "\\src\\main\\java\\abhishekpateriya\\resources\\GlobalData.properties");

        prop.load(fis);
        // Priority: System property > properties file
        String browserName = System.getProperty("browser") != null
                ? System.getProperty("browser")
                : prop.getProperty("browser");

        if (browserName.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();//cucumber
            driver = new EdgeDriver();

        } else if (browserName.toLowerCase().contains("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();

            if (browserName.toLowerCase().contains("headless")) {
                options.addArguments("--headless");
                options.addArguments("--width=1440");
                options.addArguments("--height=900");
            }

            driver = new FirefoxDriver(options);

        } else if (browserName.toLowerCase().contains("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();

            if (browserName.toLowerCase().contains("headless")) {
                options.addArguments("--headless=new");
//                options.addArguments("window-size=1440,900");
            }

            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440,900));
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public LandingPage launchApplication() throws IOException {
        driver = initializeDriver();//cucumber
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }

    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
        String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});
    }

    public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
        FileUtils.copyFile(source, file);
        return file.getAbsolutePath();
    }
}
