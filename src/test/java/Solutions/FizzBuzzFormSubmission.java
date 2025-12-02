package Solutions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.htmlunit.HtmlUnitDriver;

public class FizzBuzzFormSubmission {

	 //Fill the form
//	public static void fillForm(WebDriver driver, String pageUrl) {
//		driver.get(pageUrl);
//
//		// Fill each form field using name attributes
//		driver.findElement(By.name("firstName")).sendKeys("Fizz");
//		driver.findElement(By.name("lastName")).sendKeys("Buzz");
//		driver.findElement(By.name("email")).sendKeys("fizz_buzz@hackerrank.com");
//		driver.findElement(By.name("password")).sendKeys("fizz_buzz@Hrw");
//		driver.findElement(By.name("confirmPassword")).sendKeys("c_fizz_buzz@Hrw");
//	}
//
//	// Submit the form
//	public static void submitForm(WebDriver driver) {
//		// Click the submit button (works for <button> or <input type='submit'>)
//		driver.findElement(By.tagName("button")).click();
//	}

	public static void fillForm(WebDriver driver, String pageUrl) {
		driver.get(pageUrl);
		driver.findElement(By.name("firstName")).sendKeys("Fizz");
		driver.findElement(By.name("lastName")).sendKeys("Buzz");
		driver.findElement(By.name("email")).sendKeys("fizz_buzz@hackerrank.com");
		driver.findElement(By.name("password")).sendKeys("'fizz_buzz@Hrw");
		driver.findElement(By.name("confirmPassword")).sendKeys("c_fizz_buzz@Hrw");
	}

	public static void submitForm(WebDriver driver) {
		driver.findElement(By.tagName("button")).click();
	}
	// Test example
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Registration-Form/home.html";
		fillForm(driver, url);
		submitForm(driver);
		// Print page text after submission
		System.out.println("Page after submission:\n" + driver.findElement(By.tagName("body")).getText());

		driver.quit();
	}
}