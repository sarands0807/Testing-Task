package Pages2;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class LoginPg {
		WebDriver d;
		private By uid=By.xpath("//input[@id='first_name']");
		private By last = By.xpath("//input[@id='last_name']");
		private By email = By.xpath("//input[@id='email']");
		private By pwd =   By.xpath("//input[@id='password']");
		private By create = By.xpath("//input[@value='Create']");
		
		public LoginPg(WebDriver d) {
			this.d=d;
			
		}
		
		public void enterUserName(String username) throws InterruptedException {
			Thread.sleep(3000);
			
			d.findElement(uid).sendKeys(username);
			
		}
		
	public void enterUserlast(String lastn) throws InterruptedException {
		Thread.sleep(3000);
			
			d.findElement(last).sendKeys(lastn);

	}


	public void enterUserEmail(String emailn) throws InterruptedException {
		Thread.sleep(3000);
		
		d.findElement(email).sendKeys(emailn);

	}
	public void enterUserPwd(String password) throws InterruptedException {
		Thread.sleep(3000);
		
		d.findElement(pwd).sendKeys(password);
	}
	public  void createClick () throws InterruptedException{
		Thread.sleep(3000);
		
		d.findElement(create).click();;

	}
	}


