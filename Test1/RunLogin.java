package Test1;

import org.testng.annotations.Test;

import Base1.LaunchWebPage;
import Pages.Loginpage;

public class RunLogin extends LaunchWebPage {
  @Test
  public void run() {
	  Loginpage lp=new Loginpage(dr);
	  lp.enterUserName("abcd");
	  lp.enterPassword("1223");
  }
}