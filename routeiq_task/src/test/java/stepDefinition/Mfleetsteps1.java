package stepDefinition;

import org.testng.Assert;

import driverFactory.Driverfactory1;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Mfleetpage1;
import pages.Loginpage1;

public class Mfleetsteps1 {
    
	Loginpage1 lp = new Loginpage1(Driverfactory1.getDriver());
	Mfleetpage1 fs = new Mfleetpage1(Driverfactory1.getDriver());

	
	//1st scenario
	
	@When("the user clicks on the Fleet Management module")
	public void the_user_clicks_on_the_fleet_management_module() {
	 
		fs.clickFleetManagement();
	}

	@Then("the Fleet page should be displayed")
	public void the_fleet_page_should_be_displayed() {
	    
		Assert.assertTrue(fs.isFleetPageDisplayed(), "Fleet page is not displayed");
		System.out.println("the Fleet page should be displayed");
	}
	
	
//2nd scenario
	
	@And("user clicks the Add vehicle button")
	public void user_clicks_the_add_vehicle_button() {
		
		fs.clickAddVehicle();
	}

	@Then("Add new fleet vehicle screen should be displayed")
	public void add_new_fleet_vehicle_screen_should_be_displayed() {
	    
		String actualTitle = fs.getAddVehicleScreenTitle();
		Assert.assertEquals(actualTitle, "Add new fleet vehicle", "Add new fleet vehicle screen title mismatch");
		System.out.println("Add new fleet vehicle screen is displayed");
		
	}


	//3rd scenario

	@When("the user enters registration number {string}")
	public void the_user_enters_registration_number(String string) {
	   
		fs.enterRegistrationNumber(string);
	}

	@When("the user enters make and model class {string}")
	public void the_user_enters_make_and_model_class(String string) {
	    
		fs.enterMakeModel(string);
	}

	@When("the user selects fuel type {string}")
	public void the_user_selects_fuel_type(String string) {
	    
		fs.selectFuelType(string);
	}

	@When("the user enters payload capacity {string}")
	public void the_user_enters_payload_capacity(String string) {
	    
		fs.enterPayloadCapacity(string);
	}

	@When("the user enters volumetric capacity {string}")
	public void the_user_enters_volumetric_capacity(String string) {
	    
		fs.enterVolumetricCapacity(string);
	}

	@When("the user selects body type {string}")
	public void the_user_selects_body_type(String string) {
	   
		fs.selectBodyType(string);
	}

	@When("the user enters OBD-II telematics unit {string}")
	public void the_user_enters_obd_ii_telematics_unit(String string) {
	    
		fs.enterTelematicsUnit(string);
	}

	@When("the user enters initial odometer reading {string}")
	public void the_user_enters_initial_odometer_reading(String string) {
	    
		fs.enterOdometerReading(string);
	}

	@When("the user enters fuel calibration {string}")
	public void the_user_enters_fuel_calibration(String string) {
	    
		fs.enterFuelCalibration(string);
	}

	@When("the user selects assigned primary driver {string}")
	public void the_user_selects_assigned_primary_driver(String string) {
	    
		fs.selectAssignedDriver(string);
	}

	@When("the user selects authorized operating corridor {string}")
	public void the_user_selects_authorized_operating_corridor(String string) {
	    
		fs.selectCorridor(string);
	}

	@When("the user clicks the Register and activate vehicle button")
	public void the_user_clicks_the_register_and_activate_vehicle_button() {
	    
		fs.clickRegisterVehicle();
	}

	@Then("the {string} message should be displayed")
	public void the_message_should_be_displayed(String string) {
	  
		System.out.println("message should be displayed");
		String actualResult = fs.getVehicleMessage(string);
		Assert.assertEquals(actualResult, string, "Message mismatch");
		System.out.println(actualResult + " message is displayed");
		
	}

//4th scenario

@When("user clicks the Export CSV button")
public void user_clicks_the_export_csv_button() {
    
	fs.exportcsvbutton();
}

@Then("the CSV file should be downloaded")
public void the_csv_file_should_be_downloaded() {
   	
	System.out.println("CSV file should be downloaded");
	String actualResult = fs.getExportCsvToastMsg();
	String actualText = actualResult.replaceAll("[0-9]", "").trim(); 
	Assert.assertEquals(actualText, "vehicles exported", "CSV toast message mismatch");
	System.out.println(actualResult + " message is displayed");
	
}

//5th scenario

@When("user clicks the All status filter button")
public void user_clicks_the_all_status_filter_button() {
   	
	fs.clickAllButton();
}

@Then("only All related vehicles should be displayed in the Fleet table")
public void only_all_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("All records : " + totalRecords);
}

@When("user clicks the Available status filter button")
public void user_clicks_the_available_status_filter_button() {
   
	fs.clickAvailableButton();
}

@Then("only Available related vehicles should be displayed in the Fleet table")
public void only_available_related_vehicles_should_be_displayed_in_the_fleet_table() {
	
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Available records : " + totalRecords);
		
}

@When("user clicks the Assigned status filter button")
public void user_clicks_the_assigned_status_filter_button() {
	fs.clickAssignedButton();
}

@Then("only Assigned related vehicles should be displayed in the Fleet table")
public void only_assigned_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Assigned records : " + totalRecords);
}
@When("user clicks the On route status filter button")
public void user_clicks_the_on_route_status_filter_button() {
    
	fs.clickOnRouteButton();
}
@Then("only On route related vehicles should be displayed in the Fleet table")
public void only_on_route_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("On route records : " + totalRecords);
}
@When("user clicks the Delayed status filter button")
public void user_clicks_the_delayed_status_filter_button() {
   
	fs.clickDelayedButton();
}
@Then("only Delayed related vehicles should be displayed in the Fleet table")
public void only_delayed_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Delayed records : " + totalRecords);
}
@When("user clicks the Maintenance status filter button")
public void user_clicks_the_maintenance_status_filter_button() {
    
	fs.clickMaintenanceButton();
}
@Then("only Maintenance related vehicles should be displayed in the Fleet table")
public void only_maintenance_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Maintenance records : " + totalRecords);
	
}
@When("user clicks the Offline status filter button")
public void user_clicks_the_offline_status_filter_button() {
    
	fs.clickOfflineButton();
}
@Then("only Offline related vehicles should be displayed in the Fleet table")
public void only_offline_related_vehicles_should_be_displayed_in_the_fleet_table() {
   
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Offline records : " + totalRecords);
}

//6th scenario

@When("user enters a valid registration number in the search box")
public void user_enters_a_valid_registration_number_in_the_search_box() {
    
	fs.enterSearchText();
}
@Then("only the searched registration number vehicles should be displayed in the Fleet table")
public void only_the_searched_registration_number_vehicles_should_be_displayed_in_the_fleet_table() {
   
	Assert.assertTrue(fs.SearchedVehicleDisplayed(), "MH-04-JK-5514 is not displayed in the table");
}
@When("user enters a valid model in the search box")
public void user_enters_a_valid_model_in_the_search_box() {
    
	fs.enterModelSearchText();
}
@Then("only the searched model vehicles should be displayed in the Fleet table")
public void only_the_searched_model_vehicles_should_be_displayed_in_the_fleet_table() {
   
	Assert.assertTrue(fs.SearchedModelDisplayed(), "Tata maximo is not displayed in the table");
}
@When("user enters a valid driver name in the search box")
public void user_enters_a_valid_driver_name_in_the_search_box() {
    
	fs.enterDriverSearchText();
}
@Then("only the searched driver vehicles should be displayed in the Fleet table")
public void only_the_searched_driver_vehicles_should_be_displayed_in_the_fleet_table() {
    
	Assert.assertTrue(fs.SearchedDriverDisplayed(), "Sample 14 is not displayed in the table");
}
@When("user enters an invalid value in the search box")
public void user_enters_an_invalid_value_in_the_search_box() {
    
	fs.enterInvalidSearchText();
}
@Then("no vehicles should be displayed in the Fleet table")
public void no_vehicles_should_be_displayed_in_the_fleet_table() {
   
	Assert.assertTrue(fs.NoVehiclesMessageDisplayed(), "Vehicles are displayed for invalid search");
}


//7th scenario

@When("user clicks the powertrain filter dropdown")
public void user_clicks_the_powertrain_filter_dropdown() {
    
	fs.clickPowertrainDropdown();
}
@When("user selects All Powertrains in the powertrain dropdown")
public void user_selects_all_powertrains_in_the_powertrain_dropdown() {
    
	fs.selectAllPowertrains();
}
@Then("All Powertrains related vehicles should be displayed in the Fleet table")
public void all_powertrains_related_vehicles_should_be_displayed_in_the_fleet_table() {
	
	int totalRecords = fs.countAllPageRecords();
	System.out.println("All Powertrains records : " + totalRecords);
	
}
@When("user selects Diesel in the powertrain dropdown")
public void user_selects_diesel_in_the_powertrain_dropdown() {
    
	fs.selectDiesel();
}
@Then("Diesel related vehicles should be displayed in the Fleet table")
public void diesel_related_vehicles_should_be_displayed_in_the_fleet_table() {
   
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Diesel records : " + totalRecords);
	
}
@When("user selects CNG in the powertrain dropdown")
public void user_selects_cng_in_the_powertrain_dropdown() {
    
	fs.selectCNG();
}
@Then("CNG related vehicles should be displayed in the Fleet table")
public void cng_related_vehicles_should_be_displayed_in_the_fleet_table() {
   
	int totalRecords = fs.countAllPageRecords();
	System.out.println("CNG records : " + totalRecords);
}

@When("user selects EV in the powertrain dropdown")
public void user_selects_ev_in_the_powertrain_dropdown() {
	fs.selectEV();
}

@Then("EV related vehicles should be displayed in the Fleet table")
public void ev_related_vehicles_should_be_displayed_in_the_fleet_table() {
	int totalRecords = fs.countAllPageRecords();
	System.out.println("EV records : " + totalRecords);	
}


//8th scenario

@When("user clicks the zone filter dropdown")
public void user_clicks_the_zone_filter_dropdown() {
	
	fs.clickZoneDropdown();
}

@When("user selects All Hub Zones in the zone dropdown")
public void user_selects_all_hub_zones_in_the_zone_dropdown() {
	
	fs.selectAllHubZones();
}

@Then("All Hub Zones related vehicles should be displayed in the Fleet table")
public void all_hub_zones_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("All Hub Zones records : " + totalRecords);
}
@When("user selects Thane West in the zone dropdown")
public void user_selects_thane_west_in_the_zone_dropdown() {
    
	fs.selectThaneWest();
}
@Then("Thane West related vehicles should be displayed in the Fleet table")
public void thane_west_related_vehicles_should_be_displayed_in_the_fleet_table() {
  
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Thane West records : " + totalRecords);
}
@When("user selects Navi Mumbai in the zone dropdown")
public void user_selects_navi_mumbai_in_the_zone_dropdown() {
   
	fs.selectNaviMumbai();
}
@Then("Navi Mumbai related vehicles should be displayed in the Fleet table")
public void navi_mumbai_related_vehicles_should_be_displayed_in_the_fleet_table() {
  
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Navi Mumbai records : " + totalRecords);
}
@When("user selects New Delhi in the zone dropdown")
public void user_selects_new_delhi_in_the_zone_dropdown() {
    
	fs.selectNewDelhi();
}
@Then("New Delhi related vehicles should be displayed in the Fleet table")
public void new_delhi_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("New Delhi records : " + totalRecords);
}
@When("user selects Kolkata in the zone dropdown")
public void user_selects_kolkata_in_the_zone_dropdown() {
    
	fs.selectKolkata();
}
@Then("Kolkata related vehicles should be displayed in the Fleet table")
public void kolkata_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Kolkata records : " + totalRecords);
}
@When("user selects Bengaluru in the zone dropdown")
public void user_selects_bengaluru_in_the_zone_dropdown() {
    
	fs.selectBengaluru();
}
@Then("Bengaluru related vehicles should be displayed in the Fleet table")
public void bengaluru_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Bengaluru records : " + totalRecords);
}
@When("user selects Hyderabad in the zone dropdown")
public void user_selects_hyderabad_in_the_zone_dropdown() {
    
	fs.selectHyderabad();
}
@Then("Hyderabad related vehicles should be displayed in the Fleet table")
public void hyderabad_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Hyderabad records : " + totalRecords);
}
@When("user selects Pune in the zone dropdown")
public void user_selects_pune_in_the_zone_dropdown() {
   
	fs.selectPune();
}
@Then("Pune related vehicles should be displayed in the Fleet table")
public void pune_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Pune records : " + totalRecords);
}
@When("user selects Bhiwandi Hub in the zone dropdown")
public void user_selects_bhiwandi_hub_in_the_zone_dropdown() {
   
	fs.selectBhiwandiHub();
}
@Then("Bhiwandi Hub related vehicles should be displayed in the Fleet table")
public void bhiwandi_hub_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Bhiwandi Hub records : " + totalRecords);
}
@When("user selects Bhiwandi central hub in the zone dropdown")
public void user_selects_bhiwandi_central_hub_in_the_zone_dropdown() {
    
	fs.selectBhiwandiCentralHub();
}
@Then("Bhiwandi central hub related vehicles should be displayed in the Fleet table")
public void bhiwandi_central_hub_related_vehicles_should_be_displayed_in_the_fleet_table() {
    
	int totalRecords = fs.countAllPageRecords();
	System.out.println("Bhiwandi central hub records : " + totalRecords);
}

//9th scenario

@When("user searches for the registration number in the search box")
public void user_searches_for_the_registration_number_in_the_search_box() {
    
	fs.enterSearchText();
}
@When("user clicks the Edit option for the concerned vehicle")
public void user_clicks_the_edit_option_for_the_concerned_vehicle() {
    
	fs.clickEditVehicle();
}
@Then("the Edit vehicle screen should be displayed")
public void the_edit_vehicle_screen_should_be_displayed() {
   
	String actualTitle = fs.getEditVehicleScreenTitle();
	Assert.assertEquals(actualTitle, "Edit fleet vehicle", "Edit fleet vehicle screen title mismatch");
	System.out.println("Edit fleet vehicle screen is displayed");
	
}
@When("user updates the Registration Number field")
public void user_updates_the_registration_number_field() {
   
	fs.updateRegistrationNumber("MH-04-JK-5515");
}
@When("user updates the Make & Model field")
public void user_updates_the_make_model_field() {
   
	fs.updateMakeModel("Eicher Pro 2052");
}
@When("user updates the Fuel Type field")
public void user_updates_the_fuel_type_field() {
	
	fs.selectFuelType("CNG");
	
}
@When("user updates the Payload Capacity field")
public void user_updates_the_payload_capacity_field() {
    
	fs.enterPayloadCapacity("21");
}
@When("user updates the OBD-II Telematics Unit field")
public void user_updates_the_obd_ii_telematics_unit_field() {
   
	fs.updateTelematicsUnit("OBD-IN-88915-C");
}
@When("user clicks the Save button")
public void user_clicks_the_save_button() {
   
	fs.clickSaveChanges();
}
@Then("vehicle updated successfully notification should be displayed")
public void vehicle_updated_successfully_notification_should_be_displayed() {
    
	String actualResult = fs.getvehicleadd_successToastMsg();
	System.out.println(actualResult + " message is displayed");
	Assert.assertEquals(actualResult, "Vehicle updated.", "Vehicle update message mismatch");
}


//10th scenario

@When("user searches for the vehicle to delete in the search box")
public void user_searches_for_the_vehicle_to_delete_in_the_search_box() {
	fs.SearchTextforDelete();
}
@When("user clicks the Delete option for the searched vehicle")
public void user_clicks_the_delete_option_for_the_searched_vehicle() {
	fs.clickDeleteVehicle();
}
@When("user clicks Yes delete on the confirm delete screen")
public void user_clicks_yes_delete_on_the_confirm_delete_screen() {
    
	fs.clickYesDelete();
}
@Then("vehicle deleted successfully notification should be displayed")
public void vehicle_deleted_successfully_notification_should_be_displayed() {
    
	String actualResult = fs.getvehicleadd_successToastMsg();
	System.out.println(actualResult + " message is displayed");
	Assert.assertEquals(actualResult, "Vehicle deleted.", "Vehicle delete message mismatch");
}

//11th scenario

@And("user clicks a vehicle in the Fleet table")
public void user_clicks_a_vehicle_in_the_fleet_table() {
	     fs.enterSearchText();
	     fs.clickSearchedVehicle(); 
}
@Then("the vehicle view screen should be displayed for the concerned vehicle")
public void the_vehicle_view_screen_should_be_displayed_for_the_concerned_vehicle() {
    
	String actualHeading = fs.getVehicleViewHeading();
	Assert.assertEquals(actualHeading, "MH-04-JK-5514", "Vehicle view screen heading mismatch");
	System.out.println(actualHeading + " vehicle view screen is displayed");
}
@When("user clicks the second, third and first tabs in the vehicle view screen")
public void user_clicks_the_second_third_and_first_tabs_in_the_vehicle_view_screen() {
    
	fs.clickAssignmentsTab();     
	fs.clickMaintenanceTab();     
	fs.clickDetailsTab(); 
}
@Then("the concerned tab details should be displayed")
public void the_concerned_tab_details_should_be_displayed() {
   
	System.out.println("concerned tab details are displayed");
}

@When("user clicks the close icon on the vehicle view screen")
public void user_clicks_the_close_icon_on_the_vehicle_view_screen() {
   
	fs.clickCloseVehicleView();
}
@Then("the vehicle view screen should be closed")
public void the_vehicle_view_screen_should_be_closed() {
  
	System.out.println("the vehicle view screen should be closed");
}


//12th scenario

@And("user clicks the Rows per page dropdown")
public void user_clicks_the_rows_per_page_dropdown() {
	
	fs.clickRowsPerPageDropdown();
}

@When("user selects ten in the Rows per page dropdown")
public void user_selects_ten_in_the_rows_per_page_dropdown() {
    
	fs.selectTenRowsPerPage();
}
@Then("the Fleet table record count should not be more than ten")
public void the_fleet_table_record_count_should_not_be_more_than_ten() {
    
	int rowCount = fs.TableRowCountAfterLoad();
	System.out.println("Rows for 10 per page : " + rowCount);
	Assert.assertTrue(rowCount <= 10, "More than 10 rows displayed");
}
@When("user selects twentyfive in the Rows per page dropdown")
public void user_selects_twentyfive_in_the_rows_per_page_dropdown() {
    
	fs.selectTwentyFiveRowsPerPage();
}
@Then("the Fleet table record count should not be more than twentyfive")
public void the_fleet_table_record_count_should_not_be_more_than_twentyfive() {
    
	int rowCount = fs.TableRowCountAfterLoad();
	System.out.println("Rows for 25 per page : " + rowCount);
	Assert.assertTrue(rowCount <= 25, "More than 25 rows displayed");
}
@When("user selects fifty in the Rows per page dropdown")
public void user_selects_fifty_in_the_rows_per_page_dropdown() {
   
	fs.selectFiftyRowsPerPage1();
}
@Then("the Fleet table record count should not be more than fifty")
public void the_fleet_table_record_count_should_not_be_more_than_fifty() {
    
	int rowCount = fs.TableRowCountAfterLoad();
	System.out.println("Rows for 50 per page : " + rowCount);
	Assert.assertTrue(rowCount <= 50, "More than 50 rows displayed");
}

}


