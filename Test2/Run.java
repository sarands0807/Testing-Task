package Test2;

import org.testng.annotations.Test;

import Base2.Launch;

import Pages2.LoginPg;

public class Run extends Launch {
	
  @Test
  public void run1() throws InterruptedException {
	  LoginPg lp =new LoginPg(d);
	  lp.enterUserName("Saran");
	  lp.enterUserlast("");
	  lp.enterUserEmail("rahul.s@gamil.com");
	  lp.enterUserPwd("Rahul123");
	  lp.createClick();
  }
}