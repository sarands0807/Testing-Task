package test;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.testng.annotations.Test;

	public class NewTest {
	  @Test
	  public void f() {
		  WebDriver d= new ChromeDriver();
		    d.get("https://practicetestautomation.com/practice-test-login/");
		    WebElement we=d.findElement(By.id("username"));
		    Actions act= new Actions(d);
		    //act.moveToElement(we).contextClick().build().perform();
		    act.contextClick(we).build().perform();
		    we.sendKeys("abcd");
		    act.doubleClick(we).build().perform();// double click
	  }

}
