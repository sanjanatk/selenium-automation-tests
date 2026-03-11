import javax.swing.plaf.synth.SynthScrollBarUI;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.w3c.dom.html.HTMLDivElement;

public class ToLearnXpathbyAxis {
public static void main(String[] args) {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/vaisa/Desktop/HTML/table.html");
	String collection = driver.findElement(By.xpath(("//td[text()='avesham']/following-sibling::td[2]"))).getText();
	String position = driver.findElement(By.xpath(("//td[text()='avesham']/preceding-sibling::td[1]"))).getText();
System.out.println(collection);
System.out.println(position);
}
}
