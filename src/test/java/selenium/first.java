package selenium;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class first {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.findElement(By.className("theme-btn")).click();
		driver.findElement(By.cssSelector("#name")).sendKeys("Shrey");
		driver.findElement(By.id("email")).sendKeys("kumarshrey490@gmail.com");


	}

}
