package Base1;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class LaunchWebPage {
	protected WebDriver dr;
  @Test
  public void f() {
  }
  @BeforeMethod
  public void setUp() {
	  dr=new ChromeDriver();
	  dr.get("https://practice.expandtesting.com/login");
	  dr.manage().window().maximize();
  }

  @AfterMethod
  public void tearDown() throws InterruptedException {
	  Thread.sleep(3000);
	  dr.quit();
  }

}
