package DatePickerEx;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class DatePickarnext {

    static String ExpYear = "2021";
    static String Expmonth = "August";
    static String Expdate = "10";

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Datepicker.html");
        driver.findElement(By.id("datepicker1")).click();

        while(true)
        {
            String ActYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            String Actmonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();

            if(ActYear.equals(ExpYear) && Actmonth.equalsIgnoreCase(Expmonth))
            {
                List<WebElement> daylist = driver.findElements(By.xpath("//table//tbody//tr//td"));

                for(WebElement e : daylist)
                {
                    if(e.getText().equals(Expdate))
                    {
                        e.click();
                        break;
                    }
                }
                break;
            }
            else
            {
               
                driver.findElement(By.xpath("//span[@class='ui-icon-circle-triangle-w']")).click();
            }
        }

    }
}
