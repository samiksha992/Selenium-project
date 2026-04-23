package ActionEx;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollBarEx {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		Actions action=new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		action.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(3000);
		action.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(3000);
		action.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(3000);
		action.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(3000);
		action.keyDown(Keys.END).perform();
		Thread.sleep(3000);
		action.keyDown(Keys.HOME).perform();
		Thread.sleep(3000);

	}

}
