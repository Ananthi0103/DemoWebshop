package CreateUser;

import org.testng.annotations.Test;

public class GroupExec {
	@Test(groups = "SmokeTest")
	public void LoginTest() {
		System.out.println("Executing Login Test");
	}
	@Test(groups = "SmokeTest")
	public void RegisterTest() {
		System.out.println("Executing Register Test");
	}
	@Test

	public void SearchTest() {

		System.out.println("Executing Search Test");

	}
}
