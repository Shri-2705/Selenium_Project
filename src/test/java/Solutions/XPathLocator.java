package Solutions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathLocator {
// Method 1: Relative XPath
	public String relativeXPathForInput(WebDriver driver, String pageUrl) throws InterruptedException {
		Thread.sleep(3000);
		driver.get(pageUrl);
		return "//div[@id='bucket']//input";
	}

	// Method 2: Absolute XPath
	public String absoluteXPathForInput(WebDriver driver, String pageUrl) {
		driver.get(pageUrl);
		return "/html/body//div[@id='bucket']//input";
	}

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String url = "file:///C:/Users/bhagyashri.chouhan/AppData/Local/Temp/328dc025-cd20-4421-910c-d26c9dd6ef10_Selenium-practice-html-code%201.zip.f10/Selenium-practice-html-code%201/Registration-Form/home.html";

		XPathLocator locator = new XPathLocator();
		System.out.println("Relative XPath: " + locator.relativeXPathForInput(driver, url));
		System.out.println("Absolute XPath: " + locator.absoluteXPathForInput(driver, url));

		driver.quit();
	}
}