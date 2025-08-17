package workingwith_actions;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class actionsmouse {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	//	driver.get("https://www.facebook.com/");
		
	//	 WebElement logbtn=driver.findElement(By.name("login"));
		 Actions ac =new Actions(driver);
	/*	ac.moveToElement(logbtn).build().perform();
		ac.contextClick().build().perform();
		Thread.sleep(3000);
		ac.doubleClick().build().perform();
	*///	Thread.sleep(3000);
		    driver.get("https://yonobusiness.sbi/login/yonobusinesslogin");
			driver.findElement(By.id("password")).sendKeys("puneet    superstar");
			WebElement eyesbi= driver.findElement(By.xpath("//input[@type='password']/..//button"));
			ac.clickAndHold(eyesbi).build().perform(); 
		 	Thread.sleep(3000);
		    ac.release(eyesbi).build().perform();
		   Thread.sleep(3000);
	       WebElement keyboard = driver.findElement(By.xpath("//input[@type='password']/following-sibling::div/label/img"));
			ac.click(keyboard).build().perform();
			Thread.sleep(3000);
			driver.quit();
	}

}
