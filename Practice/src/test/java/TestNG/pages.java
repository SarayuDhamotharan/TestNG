package TestNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pages {
	
	WebDriver d;

    public pages(WebDriver driver) {
		this.d=driver;
	}
    public pages username(String User) {
		WebElement username = d.findElement(By.id("email"));
		username.sendKeys(User);
		return this;
		}
    public pages Password(String pass) {
		WebElement password = d.findElement(By.id("pass"));
		password.sendKeys(pass);
		return this;
		}
		public  pages clicklogin(){
			WebElement log = d.findElement(By.name("login"));
			log.click();
			return this;
		}
		public void all(String user,String pass) {
			username(user);
			Password(pass);
			clicklogin();
		}
		
	}
	


