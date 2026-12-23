package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\features"},
		glue = {"stepDefinition","hooks"},
		plugin = {"pretty","html:target/cucumber-report.html"},
		//tags = "@Fleetpage or @Addnewfleetscreen or @Addnewvehicle or @ExportCSV or @StatusFilter or @SearchFilter or @PowertrainFilter or @ZoneFilter or @EditVehicle or @DeleteVehicle or @VehicleViewScreen or @RowsPerPage",
		tags = "@Signout",
		dryRun = false
		)

public class Testrunner1 extends AbstractTestNGCucumberTests {

}
