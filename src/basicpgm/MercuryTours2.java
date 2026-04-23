package basicpgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MercuryTours2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
				driver.findElement(By.name("userName")).sendKeys("abcd");
				driver.findElement(By.name("password")).sendKeys("1234");
				driver.findElement(By.name("submit")).click();
		
	}

}
