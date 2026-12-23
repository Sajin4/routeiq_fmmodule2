package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import driverFactory.Driverfactory1;
import utilities.Configreader1;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks1 {

	private static Driverfactory1 driverFactory;

	@Before(order = 0)
	public void loadConfig() {

		new Configreader1().init_prop();

	}

	@Before(order = 1)
	public static void launchBrowser() {
		driverFactory = new Driverfactory1();
		driverFactory.init_browser(Configreader1.getProperty("browser"));
		driverFactory.configBrowser(); //clear cookies + maximize
		Driverfactory1.getDriver().get(Configreader1.getProperty("url"));

	}
	
	@After()
	public void tearDown(Scenario scenario) {
		WebDriver driver = driverFactory.getDriver();
		if (scenario.isFailed() && driver != null) {

			byte[] screenshotAs = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            //screenshot my path
			scenario.attach(screenshotAs, "image/png", "Failed Screenshot");

		}

	/*	if (driver != null) {
			driver.quit();
			Driverfactory1.unload(); 
		} 
           */
	}

}

