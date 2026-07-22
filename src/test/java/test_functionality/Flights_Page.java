package test_functionality;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flights_Page {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		Actions act=new Actions(driver);
		
		driver.manage().window().maximize();
		
//		driver.manage().deleteAllCookies();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.makemytrip.com/");
		
		Thread.sleep(5000);
		
		System.out.println(driver.getTitle());
		
//		Closing the AI Chat
		driver.findElement(By.xpath("//div[@class='tp-dt-header-icon'][2]")).click();
		
//		Closing the Login window
		driver.findElement(By.cssSelector("span.commonModal__close")).click();
		
		act.moveByOffset(10, 10).click().perform();
		
		
		
//		Thread.sleep(5000);
		
//		driver.findElement(By.cssSelector("span.chFlights")).click();
		
		Thread.sleep(5000);
		
//		driver.findElement(By.xpath("(//div[@class='fareCardItem '])[2]")).click();
		
		driver.quit();

	}

}
