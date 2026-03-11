import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.browser.Browser.GetWindowForTargetResponse;

import net.bytebuddy.implementation.bytecode.Division;

public class ToLearnswitcTo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/26");
		Thread.sleep(15000);
		driver.findElement(By.id("compare")).click();
		String parentId = driver.getWindowHandle();
		Set<String> allWindowIds = driver.getWindowHandles();
		for(String id:allWindowIds) {
			driver.switchTo().window(id);
Thread.sleep(15000);
			String url = driver.getCurrentUrl();  
			if(url.contains("amazon"))
				
			{
				 Point position = driver.manage().window().getPosition();
				   System.out.println(position); 
					System.out.println(position.getX());	
					System.out.println(position.getY());
			}
				System.out.println(url);
			}
		}
		
	}


