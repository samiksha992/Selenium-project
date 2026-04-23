package basicpgm;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/radio-button");
		
		WebElement radio=driver.findElement(By.xpath("//label[@for=\\\"impressiveRadio\\\"]"));
		radio.click();
		
		String text=radio.getText();
		System.out.println(text);
		
		String tagname=radio.getTagName();
		System.out.println(tagname);
		
		String attribute=radio.getAttribute("for");
		System.out.println("attribute");
		
		Dimension dimension=radio.getSize();		
		System.out.println("height :" + dimension.height + "width : " + dimension.width);

	}

}
