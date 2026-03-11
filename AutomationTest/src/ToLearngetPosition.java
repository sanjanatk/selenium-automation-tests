import java.sql.Driver;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearngetPosition {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.redbus.in/");
   driver.manage().window().maximize();
 Point position = driver.manage().window().getPosition();
   System.out.println(position); 
	System.out.println(position.getX());	
	System.out.println(position.getY());
}
}
