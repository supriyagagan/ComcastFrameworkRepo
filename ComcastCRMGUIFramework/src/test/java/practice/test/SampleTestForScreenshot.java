package practice.test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class SampleTestForScreenshot {
	@Test
	public void sampleTest() throws IOException {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("https://www.facebook.com/");
	
TakesScreenshot tks = (TakesScreenshot) driver;
	
	File src = tks.getScreenshotAs(OutputType.FILE);
	File dest = new File("./screenshot/test.png");
	
	FileHandler.copy(src, dest);
}
}

