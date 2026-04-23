package basicpgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoqaEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.findElement(By.id("userName")).sendKeys("abcd");
		driver.findElement(By.id("userEmail")).sendKeys("abcd123@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("Thane west");
		driver.findElement(By.id("permanentAddress")).sendKeys("Andheri east");
		driver.findElement(By.id("submit")).click();
	}

}
