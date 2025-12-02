package Solutions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DropDownAndCheckboxes {

	public static void fillDateOfBirth(WebDriver driver, String pageUrl) {
		driver.get(pageUrl);
		new Select(driver.findElement(By.name("month"))).selectByVisibleText("February");
		new Select(driver.findElement(By.name("day"))).selectByVisibleText("15");
		new Select(driver.findElement(By.name("year"))).selectByVisibleText("1995");
	}

	public static void answerQuestions(WebDriver driver, String pageUrl) throws InterruptedException {
		driver.get(pageUrl);
		driver.findElement(By.xpath("//input[@value='Java']")).click();
		driver.findElement(By.xpath("//input[@value='Linux']")).click();
		driver.findElement(By.xpath("//input[@value='Eclipse']")).click();
		 Thread.sleep(5000);
	}

// Main method for testinef
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Dropdown/form.html";
		fillDateOfBirth(driver, url);
		answerQuestions(driver, url);
		System.out.println("done...");
		driver.close();
	}
}

//type1
// 1. Fill Date of Birth//	public static void fillDateOfBirth(WebDriver driver, String pageUrl) {
//		driver.get(pageUrl);
//
//		// Select Month
//		WebElement monthDropdown = driver.findElement(By.name("month"));
//		Select monthSelect = new Select(monthDropdown);
//		monthSelect.selectByIndex(1); // choose second option (index starts at 0)
//
//		// Select Day (use visible text because value may not exist)
//		WebElement dayDropdown = driver.findElement(By.name("day"));
//		Select daySelect = new Select(dayDropdown);
//		daySelect.selectByVisibleText("15"); // choose day 15
//
//		// Select Year
//		WebElement yearDropdown = driver.findElement(By.name("year"));
//		Select yearSelect = new Select(yearDropdown);
//		yearSelect.selectByVisibleText("1995"); // choose year 1995
//	}
//
//	// 2. Answer Questions
//	public static void answerQuestions(WebDriver driver, String pageUrl) throws InterruptedException {
//		driver.get(pageUrl);
//		driver.findElement(By.xpath("//input[@value='Java']")).click();
//		driver.findElement(By.xpath("//input[@value='Linux']")).click();
//		driver.findElement(By.xpath("//input[@value='Eclipse']")).click();
//		//Thread.sleep(5000);
//	}
//
//	// Main method for testinef
//	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver();
//		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Dropdown/form.html";
//		fillDateOfBirth(driver, url);
//		answerQuestions(driver, url);
//		System.out.println("done...");
//		driver.close();
//	}
//}

//type2
//public static void fillDateOfBirth(WebDriver driver, String pageUrl) {
//    driver.get(pageUrl);
//    new Select(driver.findElement(By.name("month"))).selectByVisibleText("February");
//    new Select(driver.findElement(By.name("day"))).selectByVisibleText("15");
//    new Select(driver.findElement(By.name("year"))).selectByVisibleText("1995");
//}
//
//public static void answerQuestions(WebDriver driver, String pageUrl) {
//    driver.get(pageUrl);
//    Set<String> seen = new HashSet<>();
//    for (WebElement r : driver.findElements(By.xpath("//input[@type='radio']"))) {
//        String name = r.getAttribute("name");
//        if (!seen.contains(name)) { r.click(); seen.add(name); }
//    }
//}
//
//public static void main(String[] args) {
//	WebDriver driver = new ChromeDriver();
//	String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Dropdown/form.html";
//
//	fillDateOfBirth(driver, url);
//	answerQuestions(driver, url);
//
//	driver.close();
//}
//}
