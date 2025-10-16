package org.flipkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser {

	public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Mobile");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	    driver.findElement(By.xpath("//span[@id=\"productRating_LSTMOBH9JUSZHCX3JRGEPZVNT_MOBH9JUSZHCX3JRG_\"]")).click();
	    
	    
	    
	}

}
