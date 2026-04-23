package basicpgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MercuryTours1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.findElement(By.name("firstName")).sendKeys("pqr");
		driver.findElement(By.name("lastName")).sendKeys("xyz");
		driver.findElement(By.name("phone")).sendKeys("1234567890");
		driver.findElement(By.id("userName")).sendKeys("asxd123@gmail.com");
		driver.findElement(By.name("address1")).sendKeys("Dadar West");
		driver.findElement(By.name("city")).sendKeys("dadar");
		driver.findElement(By.name("state")).sendKeys("Maharashtra");
		driver.findElement(By.name("postalCode")).sendKeys("1224350");
		driver.findElement(By.name("country")).sendKeys("INDIA");
		driver.findElement(By.name("email")).sendKeys("Asdfdv");
		driver.findElement(By.name("password")).sendKeys("1234556");
		driver.findElement(By.name("confirmPassword")).sendKeys("1234556");
		driver.findElement(By.name("submit")).click();
		
		

	}

}
