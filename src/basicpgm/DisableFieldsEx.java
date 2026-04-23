package basicpgm;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DisableFieldsEx {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://proposalfinder.com/create-wedding-profile");
		
		
		driver.findElement(By.xpath("(//input[@value=\"Edit\"])[1]")).click();
		Thread.sleep(2000);
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		WebElement gender=driver.findElement(By.id("cp-gender"));
		js.executeScript("arguments[0].removeAttribute('disable')", gender);
		
		Select s1 = new Select(gender);
		s1.selectByVisibleText("Female");
		
   
		
		WebElement reli=driver.findElement(By.id("cp-religion"));
		js.executeScript("arguments[0].removeAttribute('disable')", reli);

		Select reg = new Select(reli);
		reg.selectByVisibleText("Hindu");
		
	}

}
