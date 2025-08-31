package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class actions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Actions a =new Actions(driver);
		Thread.sleep(2000);
		a.moveToElement(driver.findElement(By.cssSelector("a[data-nav-ref='nav_ya_signin']"))).contextClick().build().perform();
		//Thread.sleep(2000);
		//a.moveToElement(driver.findElement(By.cssSelector("input[id='twotabsearchtextbox']"))).click().keyDown(Keys.SHIFT).sendKeys("laptop").doubleClick().build().perform();
		//a.moveToElement(driver.findElement(By.cssSelector("input[aria-label='Search Amazon.in']"))).click().keyDown(Keys.SHIFT).sendKeys("laptop").doubleClick().build().perform();
		//hi how are you

	}

}
