package TestNG;
import org.SeleniumBase.BaseClass;
import org.testng.annotations.Test;

public class Testngclass extends BaseClass
{
	
	@Test
    public void fb() {
        new pages(driver)
            .username("sara@gmail.com")
            .Password("sara")
            .clicklogin();
    }
}