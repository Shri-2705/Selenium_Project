package Solutions;

import java.time.Duration;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import java.util.*;

public class ProductSearch {
	public static Map<String, Integer> searchprod(WebDriver driver, String searchurl, String ProdName)
			throws InterruptedException {

		driver.get(searchurl);
		Map<String, Integer> searching = new HashMap<>();
		driver.findElement(By.name("productName")).sendKeys(ProdName);
		WebElement submit = driver.findElement(By.tagName("button"));
		submit.click();
		Thread.sleep(2000);

		List<WebElement> rows = driver.findElements(By.xpath("//table//tr"));
		for (int i = 1; i < rows.size(); i++) {
			List<WebElement> cell = rows.get(i).findElements(By.tagName("td"));
			if (cell.size() < 3) {
				continue;
			}
			String productvendor = cell.get(1).getText();
			int productprice = Integer.parseInt(cell.get(2).getText());
			searching.put(productvendor, productprice);
		}
		return searching;
	}

	public static String searchMinimumPriceProduct(WebDriver driver, String searchurl, String Prodname) {
		driver.get(searchurl);
		String product = "";
		driver.findElement(By.name("productName")).sendKeys(Prodname);
		WebElement submit = driver.findElement(By.tagName("button"));
		submit.click();

		WebElement table = driver.findElement(By.xpath("//table")); 
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		int minprice = Integer.MAX_VALUE;
		for (int i = 1; i < rows.size(); i++) {
			List<WebElement> cell = rows.get(i).findElements(By.tagName("td"));
			if (cell.size() < 3) {
				continue;
			}
			int price = Integer.parseInt(cell.get(2).getText());
			if (price < minprice) {
				minprice = price;
				product = cell.get(1).getText();
			}
		}
		return product;
	}

	public static void main(String args[]) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String pageUrl = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/product-search/searchPage.html";
		Map<String, Integer> ans = searchprod(driver, pageUrl, "Laptop");
		System.out.println("complete1");
		for (String key : ans.keySet()) {
			System.out.println(key + "->" + ans.get(key));
		}
		System.out.println(searchMinimumPriceProduct(driver, pageUrl, "Laptop"));
	}
}

//String pageUrl = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/product-search/searchPage.html";
