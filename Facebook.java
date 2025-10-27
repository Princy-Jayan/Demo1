package findelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.facebook.com/");
		// syntax to find an Element-- driver.findElement(By.locatorstartegy("locator value"));
		WebElement username=driver.findElement(By.name("email"));	
		username.sendKeys("username");
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("passowrd");
		WebElement login=driver.findElement(By.name("login"));
		login.click();
		driver.quit();

	}

}
