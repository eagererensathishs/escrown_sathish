package escrowProject;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class FlipkartTestCase01 {
	
	@Test
	public void addToCartPage() throws InterruptedException, AWTException
	{
		WebDriver driver =	new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.flipkart.com/");
		ArrayList<String>a1=new ArrayList<String>();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement txt = driver.findElement(By.xpath("//input[@name='q']"));
		Thread.sleep(1000);


		txt.sendKeys("blutooth speaker bluetooth");
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1000);

		//WebElement brand = driver.findElement(By.xpath("//div[.='Brand']"));
		//WebElement boat = driver.findElement(By.xpath("//div[.='boAt']"));
		//brand.click();
		//boat.click();

		WebElement brand1 = driver.findElement(By.xpath("//div[text()='Brand']"));
		Thread.sleep(1000);
		brand1.click();
		              WebElement boat = driver.findElement(By.xpath("//div[text()='boAt']"));
		              Thread.sleep(1000);
		boat.click();
		WebElement rating = driver.findElement(By.xpath("//div[text()='4★ & above']"));
		Thread.sleep(1000);
		 rating.click();
		WebElement price =driver.findElement(By.xpath("//div[text()='Price -- Low to High']"));
		Thread.sleep(1000);
		price.click();
		Thread.sleep(1000);
		WebElement spl=driver.findElement(By.xpath("//div[text()='Special Price']"));
		Thread.sleep(1000);

		spl.click();
		Thread.sleep(1000);
		WebElement speaker=driver.findElement(By.xpath("//a[@title='boAt Aavante 1550 Plus w/ Exquisite Design, LEDs & Master Remote Control 160 W Bluetooth Soundbar']"));
		Actions a=new Actions(driver);
		a.contextClick(speaker).perform();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		driver.navigate().forward();
		//byMore.click();//
		//WebElement speaker=driver.findElement(By.xpath("//a[@title='boAt Aavante 1550 Plus w/ Exquisite Design, LEDs & Master Remote Control 160 W Bluetooth Soundbar']"));
		Thread.sleep(1000);
		Set<String> tabs = driver.getWindowHandles();
		for(String tab: tabs) {
		driver.switchTo().window(tab);
		}
		//speaker.click();
		  List<WebElement> offers = driver.findElements(By.xpath(" //div[@class='f+WmCe']"));
		System.out.println("number offers:"+offers.size());


		                   for (WebElement offer : offers) {
							String val = offer.getText();
							System.out.println(val);
		                   }
		                   JavascriptExecutor js = (JavascriptExecutor)driver;
		                   js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		                   js.executeScript("window.scrollBy(0,-300)");
		                   
		                   
		                   
		                   //cart
		              WebElement   cart = driver.findElement(By.xpath("//button[.='Add to cart']"));
		              cart.click();
		              
		              
		              //screenshot
		           TakesScreenshot ts = (TakesScreenshot)driver;
		           File  temp = ts.getScreenshotAs(OutputType.FILE);
		           File perm = new File("./Screenshot/flipkartcartpage.png");
		           try {
		               FileHandler.copy(temp, perm);
		           } catch (Exception e) {
		        	   System.out.println("Specified file is not found");
		           }
		           
		           
		           
		           
		           
		                 
		                 

		}
		}

		          

