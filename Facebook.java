package learnautomation;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) throws Throwable {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://amazon.in/");
		driver.manage().window().maximize();
		File source=driver.getScreenshotAs(OutputType.FILE);
		File destination = new File("./Sanjay/amazonpage.png");
		FileUtils.copyFile(source, destination);
		// TODO Auto-generated method stub

	}

}
