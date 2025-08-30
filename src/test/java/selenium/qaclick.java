package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class qaclick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.qaclickacademy.com/");
		System.out.println(driver.findElement(By.tagName("a")));
		System.out.println(driver.findElement(By.cssSelector(".footer-top.pt-40.pb-70")));

	}

}
