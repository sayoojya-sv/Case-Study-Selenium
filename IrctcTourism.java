package org.ictkerala.irctc;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IrctcTourism {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://irctctourism.com/");
		WebElement bus_ticket=driver.findElement(By.cssSelector("div[class='Nav-icons BusTickets']"));
		String parentid=driver.getWindowHandle();
		bus_ticket.click();
		Set<String> handles=driver.getWindowHandles();//switching new window
		for(String id:handles) {
			if(!id.equals(parentid)) {
				driver.switchTo().window(id);//new window switching.
				break;
			}
		}
		System.out.println(driver.getCurrentUrl());
		WebElement departure=driver.findElement(By.name("departFrom"));
		departure.sendKeys("Thiruvananthapuram");
		WebElement depart_to=driver.findElement(By.name("goingTo"));
		depart_to.sendKeys("Delhi");
//		WebElement date=driver.findElement(By.name("departDate"));
//		date.sendKeys("01-11-2025");
		WebElement search=driver.findElement(By.xpath("/html/body/app-root/ng-component/div[3]/div[2]/div[2]/form/div[4]/button"));
		search.click();
        
	}

}
