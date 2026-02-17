package SauceDemo;

import java.awt.Desktop.Action;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class ProfessionalEcommerceAutomation {

	static WebDriver driver;
	static WebDriverWait wait;
	
	public static void main(String[] args) {
		try {
			browserSetup();
			loginModule();
			addToCartModule();
			checkoutModule();
			actionModule();
//			windowHandleingModule();
//			alertModule();
//			iframeModule();
		} catch (Exception e) {
			// TODO: handle exception
			 System.out.println("❌ Error Occurred: " + e.getMessage());
	         e.printStackTrace();
		}
	}
//	public static void windowHandleingModule() {
//		// TODO Auto-generated method stub
//		
//	}
	public static void actionModule()throws Exception{
		
		Actions actions = new Actions( driver);
		WebElement menu= driver.findElement(By.id("react-burger-menu-btn"));
		
		actions.moveToElement(menu).click().perform();
		
		Thread.sleep(2000);
		System.out.println("Actions class exeuted");
		
	}
	

	 public static void checkoutModule() {
		// TODO Auto-generated method stub
		driver.findElement(By.id("checkout")).click();
		driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("41552asdfg");
		driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("QA");
		driver.findElement(By.id("postal-code")).sendKeys("123456");
		
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("finish")).click();
		
		String confirmation = 
				driver.findElement(By.className("complete-header")).getText();
		
		if (confirmation.equals("Thank you for your order!")) {
			System.out.println("Order completed successfully");
		}
//		takeScreenshot("OrderComplete")
	}

	public static void addToCartModule() throws Exception {
		// TODO Auto-generated method stub
	    driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click(); // XPath
	    driver.findElement(By.className("shopping_cart_link")).click();
	    
	    wait.until(ExpectedConditions.urlContains("cart"));
//	    takeScreenshot("CartPage");
	    
	}

	public static void loginModule() throws Exception{
		// TODO Auto-generated method stub
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		wait.until(ExpectedConditions.urlContains("inventory"));
		
		if (driver.getCurrentUrl().contains("inventory")) {
			System.out.println("Login Successfully");
		}
//		takeScreenshot("LoginSuccess");
	}

//	 public static void takeScreenshot(String name) throws IOException {
//
//	        String timeStamp =
//	                new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//
//	        File src =
//	                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//
//	        File dest = new File(System.getProperty("user.home")
//	                + "/Desktop/" + name + "_" + timeStamp + ".png");
//
//	        Files.copy(src.toPath(), dest.toPath());
//	    }

	public static void browserSetup() {
		// TODO Auto-generated method stub
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--incognito");
		option.addArguments("--disable-notifications");
//		option.addArguments("--start-maximized");
		
		driver = new ChromeDriver();
        driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		System.out.println("successfully brower lunched");
		
	}
	
}
