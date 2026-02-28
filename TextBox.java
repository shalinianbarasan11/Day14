//Navigate to above site, type into the text box after clicking "Click Me to view textbox" button

package seleniumpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TextBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver txt = new ChromeDriver();
	    txt.manage().window().maximize();
	    txt.get("https://vinothqaacademy.com/wait-statement/");
	    WebDriverWait wait = new WebDriverWait(txt, Duration.ofSeconds(30));
	    txt.findElement(By.id("vtsBtn")).click();
	   // txt.findElement(By.id("firstname")).sendKeys("shalini");
	    WebElement txtbox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstname")));
	    txtbox.sendKeys("shalini");
	    
	    txt.quit();
	}

}
