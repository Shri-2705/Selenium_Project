package Solutions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.htmlunit.HtmlUnitDriver;

import java.util.List;

public class ElementLocator {

	 //1. Locate input elements whose type is NOT text inside the form
	public static List<WebElement> locateNonTextTypeElements(WebDriver driver, String url) {
		driver.get(url);
		return driver.findElements(By.xpath("//form//input[@type and not(@type='text')]"));
	}

	// 2. Locate input elements whose name starts with 'contact' inside the form
	public static List<WebElement> locateContactElements(WebDriver driver, String url) {
		driver.get(url);
		return driver.findElements(By.xpath("//form//input[starts-with(@name,'contact')]"));
	}

	// 3. Locate button element having type='submit' inside the form
	public static WebElement locateSubmitElement(WebDriver driver, String url) {
		driver.get(url);
		return driver.findElement(By.xpath("//form//button[@type='submit']"));
	}

	// 4. Locate input elements whose id attribute is missing inside the form
	public static List<WebElement> locateIdMissingElements(WebDriver driver, String url) {
		driver.get(url);
		return driver.findElements(By.xpath("//form//input[not(@id)]"));
	}

	// Example main method for testing
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/ContactUs-Form/contact.html";

		List<WebElement> nonTextElements = locateNonTextTypeElements(driver, url);
		System.out.println("Non-text input elements: " + nonTextElements.size());

		List<WebElement> contactElements = locateContactElements(driver, url);
		System.out.println("Contact elements: " + contactElements.size());

		WebElement submitButton = locateSubmitElement(driver, url);
		System.out.println("Submit button text: " + submitButton.getText());

		List<WebElement> idMissingElements = locateIdMissingElements(driver, url);
		System.out.println("Elements without ID: " + idMissingElements.size());
	}
}

	
	
	
	//way2
//	public static int locatenontext(WebDriver driver, String url) {
//		driver.get(url);
//
//		// List<WebElement>temp=driver.findElements(By.xpath("//input[not(@type='text')]"));
//
//		return driver.findElements(By.xpath("//input[not(@type='text')]")).size();
//	}
//
//	public static int startswithcontact(WebDriver driver, String url) {
//
//		List<WebElement> temp = driver.findElements(By.xpath("//input[starts-with(@name,'contact')]"));
//
//		return temp.size();
//
//	}
//
//	public static int locateSubmitElement(WebDriver driver, String url) {
//
//		List<WebElement> temp = driver.findElements(By.xpath("//button[@type='submit']"));
//
//		return temp.size();
//
//	}
//
//	public static int locateIdMissingElements(WebDriver driver, String url) {
//
//		List<WebElement> temp = driver.findElements(By.xpath("//form//input[not(@id)]"));
//
//		return temp.size();
//
//	}
//
//	public static void main(String[] args) {
//
//		// TODO Auto-generated method stub
//
//		WebDriver driver = new ChromeDriver();
//
//		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/ContactUs-Form/contact.html";
//		System.out.println("Non-text input elements: " + locatenontext(driver, url));
//		System.out.println("Contact elements: " + startswithcontact(driver, url));
//		System.out.println("Submit button text: " + locateSubmitElement(driver, url));
//		System.out.println("Elements without ID: " + locateIdMissingElements(driver, url));
//
//	}
//
//}
