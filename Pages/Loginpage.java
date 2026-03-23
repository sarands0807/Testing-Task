package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	WebDriver d;
	private By uid=By.name("username");
	private By pwd=By.name("password");
	
	public Loginpage(WebDriver d) {
		this.d=d;
		
	}
	
	public void enterUserName(String username)
	{
		d.findElement(uid).sendKeys(username);
	}
	public void enterPassword(String password)
	{
		 d.findElement(pwd).sendKeys(password);
	}

}
