package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class calendarui {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String monthnumber="6";
		String date="15";
		String year="2027";
	
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.cssSelector("button[class='react-date-picker__calendar-button react-date-picker__button']")).click();
		driver.findElement(By.cssSelector("button.react-calendar__navigation__label")).click();
		driver.findElement(By.cssSelector("span[class='react-calendar__navigation__label__labelText react-calendar__navigation__label__labelText--from']")).click();
		driver.findElement(By.xpath("//button[text()='2027']")).click();
		driver.findElements(By.cssSelector(".react-calendar__tile.react-calendar__year-view__months__month")).get(Integer.parseInt(monthnumber)-1).click();
		driver.findElements(By.cssSelector(".react-calendar__tile.react-calendar__month-view__days__day")).get(Integer.parseInt(date)).click();
		System.out.println(driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).getText());

	}

}
