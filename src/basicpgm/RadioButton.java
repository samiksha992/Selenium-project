package basicpgm;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/radio-button"); 
//		driver.findElement(By.xpath("for=\"yesRadio\"]")).click();
		
		WebElement radio=driver.findElement(By.xpath("//label[@for=\"impressiveRadio\"]"));
		radio.click();
		
		//boolean enable=radio.isEnabled();
		//System.out.println(enable);
		
		//boolean display=radio.isDisplayed();
		//System.out.println(display);
		
	//	boolean Select=radio.isSelected();
		//System.out.println(Select);
		
//		String text=radio.getText();
//		System.out.println(text);
//		
//		String tagname=radio.getTagName();
//		System.out.println(tagname);
//		
	
		
	
	}

}
