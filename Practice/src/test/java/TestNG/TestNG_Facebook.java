package TestNG;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNG_Facebook {
	
	 WebDriver d;
	@BeforeClass
	public void browse() {
			
		 d=new ChromeDriver();
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
			d.get("https://www.facebook.com/");	
	}
	@AfterClass
	public  void Check()
	{
		d.quit();
		System.out.println("Finished");
	}
	@BeforeMethod
	public void name()
	{
		String title = d.getTitle();
		System.out.println(title);
	}
	@AfterMethod
	public void aftercomplete() {
		WebElement log = d.findElement(By.name("login"));
		log.click();
	}
@Test
public void testing() {
	WebElement username = d.findElement(By.id("email"));
username.sendKeys("sara@gmail.com");
WebElement password = d.findElement(By.id("pass"));
password.sendKeys("Sara");

}
	
	
	
	
	
	
	
	
	
	
	

}
