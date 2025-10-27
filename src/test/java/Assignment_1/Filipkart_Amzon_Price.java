package Assignment_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Filipkart_Amzon_Price 
{
	WebDriver driver;
	double filipkartprice;
	double amazonprice;
  @BeforeTest
  public void Setup() 
  {
	  WebDriverManager.chromedriver().setup();
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless"); 
		options.addArguments("--no-sandbox");
		options.addArguments("--disable-dev-shm-usage");
		options.addArguments("--disable-gpu");
		options.addArguments("--window-size=1920,1080");
         driver=new ChromeDriver(options);
		driver.manage().window().maximize();
  }
  @Test
  public void FlipkartPrice() throws InterruptedException
  {
	  driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iPhone XR (64GB) - Yellow");
		Thread.sleep(2000);
		WebElement el2=driver.findElement(By.xpath("//button[@class='_2iLD__']"));
		WebDriverWait wait2=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait2.until(ExpectedConditions.elementToBeClickable(el2)).click();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Apple iPhone XR (Yellow, 64 GB) (Includes EarPods, Power Adapter)']")).click();
		Thread.sleep(2000);
		WebElement fprice=driver.findElement(By.xpath("//div[contains(text(),'47,900')]"));
		String filitextprice=fprice.getText().replace("₹","").replace(",","").trim();
		System.out.println(filitextprice);
		 filipkartprice=Double.parseDouble(filitextprice);  //convert numeric value and we can compare it
		System.out.println(filipkartprice);
		System.out.println();
         System.out.println();		
		Thread.sleep(2000);

  }
  @Test(priority = 1)
  public void AmazonPrice() throws InterruptedException
  {
	  driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone XR (64GB)");
		Thread.sleep(1000);
		WebElement el= driver.findElement(By.id("nav-search-submit-button"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(el)).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h2[@aria-label='Apple iPhone 15 (128 GB) - Blue']")).click();
		Thread.sleep(3000);
		WebElement aprice=driver.findElement(By.xpath("(//span[text()='52,990'])[1]"));
		String atextprice=aprice.getText().replace(",","").trim();
		System.out.println(atextprice);
		 amazonprice=Double.parseDouble(atextprice);
		System.out.println(amazonprice);
		
  }
  @Test(priority=2)
  public void Comparison()
  {
	  if(amazonprice>filipkartprice)
		{
			System.out.println("AmazonPrice is higher than filipkartprice "+amazonprice+">"+filipkartprice);
		}
		else if(amazonprice<filipkartprice)
		{
			System.out.println("FlipkartPrice is higher than Amazonprice "+amazonprice+"<"+filipkartprice);
		}
		else
		{
			System.out.println("Both Value same "+amazonprice+"="+filipkartprice);
		}
  }
}
