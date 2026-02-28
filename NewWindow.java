//In the above given site click "New Browser window" and focus to the new window

package seleniumpractice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver browser = new ChromeDriver();
      browser.manage().window().maximize();
     // WebDriverWait wait = new WebDriverWait(browser, Duration.ofSeconds(30));
      browser.get(" https://vinothqaacademy.com/multiple-windows/");
      
      String newhandle = browser.getWindowHandle();
     // WebElement newbrow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("newbrowserwindow123")));
     // newbrow.click();
    
      browser.findElement(By.name("newbrowserwindow123")).click();
      Set<String> browhandle = browser.getWindowHandles();
      
      for(String brow:browhandle) {
    	  if(!brow.equals(newhandle)) {
    		  browser.switchTo().window(brow);
    		
    	  }
      }
      
	}

}
