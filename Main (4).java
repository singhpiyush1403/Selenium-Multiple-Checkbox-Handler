import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleCheckBox {

	public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://echoecho.com/");
	
	
	
	WebElement table = driver.findElement(By.xpath("//input[@type='text']"));
	
	List<WebElement> checkboxlist = table.findElements(By.tagName("input"));
	System.out.println(checkboxlist.size());
	for(int i=0; i<checkboxlist.size(); i++) {
		if(checkboxlist.get(i).getAttribute("value").equals("cheese")) {
		checkboxlist.get(i).click();
	}
		System.out.println(checkboxlist.get(i).getAttribute("checked")+"checked"+ checkboxlist.get(i).getAttribute("value"));
	System.out.println(driver.getTitle());
	Thread.sleep(3000);

	}
	driver.close();
	}
}


