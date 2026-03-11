import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToTakess {
public static void main(String[] args) throws IOException {
	String timestamp = LocalDateTime.now().toString().replace(":", "_");
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.amazon.in/");
	TakesScreenshot ts =(TakesScreenshot) driver;
	File temp =ts.getScreenshotAs(OutputType.FILE);
	File dest=new File("./task/"+timestamp+".png");
	FileHandler.copy(temp, dest);
	
	
}
}
