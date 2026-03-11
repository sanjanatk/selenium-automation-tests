import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.accessibility.model.AXNodeId;

public class ToLearnsetPosition {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.redbus.in/");
Point position = driver.manage().window().getPosition();
System.out.println(position);
	driver.manage().window().setPosition(new Point(10,-2));
	
	
}
}
