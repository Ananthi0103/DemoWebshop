package CreateUser;

import org.testng.annotations.Test;

import com.DemoWebShop.basecode.BaseClass;
import com.DemoWebShop.objectrepoistory.HomePage;

public class Registeruser extends BaseClass {
	@Test(groups = "smokeTest")
	public void registerUserTest() {
		wu.waiForPageLoad(driver);
		HomePage hp=new HomePage(driver);
		hp.getRegisterlink().click();
		hp.getFemaleradiobtn().click();
		hp.getFNfield().sendKeys("anushree"+ju.getRandomNum());
		hp.getLNfield().sendKeys("shiva"+ju.getRandomNum());
		hp.getEmailfield().sendKeys("ananthi"+ju.getRandomNum()+"@gmail.com");
		hp.getPwdfield().sendKeys("Ananthish"+ju.getRandomNum());
		hp.getConfirmpwd().sendKeys("Ananthish"+ju.getRandomNum());
		hp.getRegisterlink().click();
		
	}

}
