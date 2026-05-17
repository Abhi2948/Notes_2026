package abhishekpateriya.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import abhishekpateriya.TestComponents.BaseTest;
import abhishekpateriya.pageobjects.CartPage;
import abhishekpateriya.pageobjects.CheckoutPage;
import abhishekpateriya.pageobjects.ConfirmationPage;
import abhishekpateriya.pageobjects.LandingPage;
import abhishekpateriya.pageobjects.OrderPage;
import abhishekpateriya.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest{
	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData",groups= {"Purchase"})
//	public void submitOrder(String email,String password,String productName) throws IOException, InterruptedException 
//	{
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{

//		String productName = "ZARA COAT 3";

//		LandingPage landingPage =launchApplication();
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products =  productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match =cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage =cartPage.goToCheckout();
		Thread.sleep(4000);
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage =checkoutPage.submitOrder();
	    Thread.sleep(4000);
	    String confirmMessage = confirmationPage.getConfirmationMessage();
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
//	    driver.close();		
	}
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest()
	{
		//"ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("sankalppateriya@jhansi.com", "Ankurp123$");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
		
}
//	 @DataProvider
//	  public Object[][] getData()
//	  {
//	    return new Object[][]  {{"sankalppateriya@jhansi.com","Ankurp123$","ZARA COAT 3"}, {"abhishekpateria@jhansi.com","Ankurp123$","ADIDAS ORIGINAL" } };
//	    
//	  }
//	 @DataProvider
//	  public Object[][] getData()
//	  {
//		 HashMap<String,String> map = new HashMap<String,String>();
//			map.put("email", "sankalppateriya@jhansi.com");
//			map.put("password", "Ankurp123$");
//			map.put("product", "ZARA COAT 3");
//			
//			HashMap<String,String> map1 = new HashMap<String,String>();
//			map1.put("email", "abhishekpateria@jhansi.com");
//			map1.put("password", "Ankurp123$");
//			map1.put("product", "ADIDAS ORIGINAL");
//	    return new Object[][]  {{map}, {map1} };
//	    
//	  }
	 @DataProvider
		public Object[][] getData() throws IOException
		{

			
			List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")
					+"\\src\\test\\java\\abhishekpateriya\\data\\PurchaseOrder.json");
			return new Object[][]  {{data.get(0)}, {data.get(1) } };
			
			
		}
	
}
/*package abhishekpateriya.SeleniumFrameworkDesign;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import abhishekpateriya.SeleniumFrameworkDesign.pageobjects.CartPage;
import abhishekpateriya.SeleniumFrameworkDesign.pageobjects.CheckoutPage;
import abhishekpateriya.SeleniumFrameworkDesign.pageobjects.ConfirmationPage;
import abhishekpateriya.SeleniumFrameworkDesign.pageobjects.LandingPage;
import abhishekpateriya.SeleniumFrameworkDesign.pageobjects.OrderPage;
import abhishekpateriya.SeleniumFrameworkDesign.pageobjects.ProductCatalogue;
import abhishekpateriya.TestComponents.BaseTest;

import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest{
	String productName = "IPHONE 13 PRO";

	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{

		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		Thread.sleep(2000);
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		 Thread.sleep(4000);
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		

	}
	
	

	
	//Extent Reports - 
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{

		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")
				+"//src//test//java//rahulshettyacademy//SeleniumFrameworkDesign//data//PurchaseOrder.json");
		return new Object[][]  {{data.get(0)}, {data.get(1) } };
//		C:\Users\Abhishek Pateriya\Desktop\Mypreparation4ccee\Selenium_Rahul_shetty\SeleniumFrameworkDesign
//		\src\main\java\rahulshettyacademy\resources\GlobalData.properties
	}

}
*/
 