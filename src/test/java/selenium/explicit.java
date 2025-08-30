package selenium;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class explicit {
	
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String[] items= {"iphone X","Samsung Note 8","Nokia Edge","Blackberry"};
		int j=0;
		WebDriver driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("learning");
		WebElement staticdropdown=driver.findElement(By.cssSelector("select[class='form-control']"));
		Select dropdown=new Select(staticdropdown);
		dropdown.selectByIndex(0);
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
	
		addItems(driver,items);
	}
		
		public static  void addItems(WebDriver driver,String[] items)

		{

		int j=0;

		List<WebElement> products=driver.findElements(By.cssSelector("h4.card-title"));


		for(int i=0;i<products.size();i++)


		{


		

		String name=products.get(i).getText();



		//format it to get actual vegetable name

		//convert array into array list for easy search

		//  check whether name you extracted is present in arrayList or not-


		List itemsNeededList = Arrays.asList(items);



		if(itemsNeededList.contains(name))

		{


		j++;

		//click on Add to cart

		driver.findElements(By.xpath("//button[@class='btn btn-info']")).get(i).click();


		if(j==items.length)

		{

		break;

		}





		}

		}
		
		
		
		
		
		

	}

}
