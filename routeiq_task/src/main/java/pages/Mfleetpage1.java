package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.Elementutils1;

public class Mfleetpage1 {

	private final WebDriver driver;
	private Elementutils1 elementUtils1;

	public Mfleetpage1(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils1 = new Elementutils1(driver);
	}
	
	
	//1.fleetManagement locators
	
		@FindBy(xpath = "//span[text()='Fleet Management']")
		public WebElement fleetManagementMenu;

		//fleet header
		@FindBy(xpath = "//h1[text()='Fleet']")
		public WebElement fleetHeading;
		
		//add vechicle
		@FindBy(xpath = "//button[text()='Add vehicle']")
		public WebElement addVehicleButton;


	//2.Add new fleet screen locators
		
		//addvechiclescreentitle
		@FindBy(xpath = "//h1[text()='Add new fleet vehicle']")
		public WebElement addVehicleScreenTitle;
		
		//registration number
		@FindBy(xpath = "//input[@name='registrationNumber']")
		public WebElement registrationNumberField;
		
		//make model
		@FindBy(name = "makeModel")
		public WebElement makeModelField;
		
		//fuel type
		@FindBy(xpath = "//button[text()='Diesel']")
		public WebElement dieselButton;
		
		@FindBy(xpath = "//button[text()='CNG']")
		public WebElement cngButton;

		@FindBy(xpath = "//button[text()='Electric (EV)']")
		public WebElement electricButton;
		
		//payload Capacity
		@FindBy(name = "payloadCapacityKg")
		public WebElement payloadCapacityField;
		
		//volumetric Capacity
		@FindBy(name = "volumetricCapacityCbm")
		public WebElement volumetricCapacityField;
		
		//bodyType Dropdown
		@FindBy(name = "bodyType")
		public WebElement bodyTypeDropdown;
		
		//OBD-II 
		@FindBy(name = "telematicsUnit")
		public WebElement obdtelematicsUnitField;
		
		//initial odometer
		@FindBy(xpath = "//input[@name='odometerKm']")
		public WebElement odometerField;
		
		//fuel calibration
		@FindBy(xpath = "//input[@name='fuelLevel']")
		public WebElement fuelLevelField;
		
		//home terminal
		@FindBy(xpath = "//select[@name='homeTerminal']")
		public WebElement homeTerminalDropdown;
		
		//assigned driver
		@FindBy(xpath = "//select[@name='assignedDriver']")
		public WebElement assignedDriverDropdown;
		
		//authorized operating corridors
		@FindBy(xpath = "//select[contains(@class,'h-7')]")
		public WebElement corridorDropdown;
		
		
		//payload Capacity errormsg
		@FindBy(xpath = "//div[text()='Enter a value greater than 0']")
		public WebElement greaterThanZeroMessage;
		
		//volumetric errormgs
		@FindBy(xpath = "//div[text()='Enter a value greater than 0']")
		public WebElement volumetricErrorMessage;
		
		//cannot benegative errormsg
		@FindBy(xpath = "//div[text()='Cannot be negative']")
		public WebElement negativeErrorMessage;
		
		//requiredErrorMessage
		@FindBy(xpath = "//div[text()='This field is required']")
		public WebElement requiredErrorMessage;;
		
		//register
		@FindBy(xpath = "//button[@form='add-vehicle-form']")
		public WebElement registerVehicleButton;
		
		//cancel
		@FindBy(xpath = "//button[text()='Cancel']")
		public WebElement cancelButton;
		
		//vehicle addsuccessToast	
		@FindBy(xpath = "//div[contains(@class,'Toastify__toast--success')]")
		public WebElement vehicleadd_successToast;
		
		
      //3.export csv button
		@FindBy(xpath = "//button[text()='Export CSV']")
		public WebElement exportcsvButton;
		
		//export csvsuccesstoast
		@FindBy(xpath = "//div[contains(@class,'Toastify__toast--success')]")
		public WebElement exportCsvToast;
		
		
		//4.status filter buttons	
		@FindBy(xpath = "//button[contains(text(),'All')]")
		public WebElement allButton;

		@FindBy(xpath = "//button[contains(text(),'Available')]")
		public WebElement availableButton;

		@FindBy(xpath = "//button[contains(text(),'Assigned')]")
		public WebElement assignedButton;

		@FindBy(xpath = "//button[contains(text(),'On route')]")
		public WebElement onRouteButton;

		@FindBy(xpath = "//button[contains(text(),'Delayed')]")
		public WebElement delayedButton;

		@FindBy(xpath = "//button[contains(text(),'Maintenance')]")
		public WebElement maintenanceButton;

		@FindBy(xpath = "//button[contains(text(),'Offline')]")
		public WebElement offlineButton;
		
		//table vehiclerows
		@FindBy(xpath = "//table//tbody/tr[td/input[@type='checkbox']]")
		public List<WebElement> vehicleRows;
		
		//rows per page
		@FindBy(xpath = "//select[@aria-label='Rows per page']")
	    public WebElement rowsPerPageDropdown;
		
		//50th option
		@FindBy(xpath = "//select[@aria-label='Rows per page']/option[@value='50']")
		public WebElement fiftyOption;
		
		//current page button
		
		@FindBy(xpath = "//button[@aria-current='page']")
		public WebElement currentPageButton;
		
		//page 1 button
		@FindBy(xpath = "//button[@aria-label='Go to page 1']")
		public WebElement pageOneButton;
		
		//page 2 button
		@FindBy(xpath = "//button[@aria-label='Go to page 2']")
		public WebElement pageTwoButton;
		
		//previous page button
		@FindBy(xpath = "//button[@aria-label='Go to previous page']")
		public WebElement previousButton;
		
		//next page button
		@FindBy(xpath = "//button[@aria-label='Go to next page']")
		public WebElement nextButton;
		
		//4.searchBox
		@FindBy(xpath = "//input[@placeholder='Filter vehicle reg, model, or driver...']")
		public WebElement searchBox;
			
		@FindBy(xpath = "//span[contains(text(),'MH-04-JK-5514')]")
		public WebElement searchedVehicle;
		
		@FindBy(xpath = "//table//p[contains(text(),'Tata maximo')]")
	    public WebElement searchedModel;
		
		@FindBy(xpath = "//table//p[contains(text(),'Sample 14')]")
		public WebElement searchedDriver;
		
		@FindBy(xpath = "//table//td[contains(text(),'No vehicles')]")
		public WebElement noVehiclesMessage;
		
	   //5.powertrain dropdown
		@FindBy(xpath = "//select[option[text()='All Powertrains']]")
		public WebElement powertrainDropdown;
		
	   //6.Zone dropdown
		@FindBy(xpath = "//select[option[text()='All Hub Zones']]")
		public WebElement zoneDropdown;
		
	   //7.edit button
		@FindBy(xpath = "//button[@aria-label='Edit MH-04-JK-5514']")
		public WebElement editVehicleButton;
		
        //savechanges button
		@FindBy(xpath = "//button[text()='Save changes']")
		public WebElement saveChangesButton;
		
		//edit vechiclescreen
		@FindBy(xpath = "//h1[text()='Edit fleet vehicle']")
	    public WebElement editVehicleScreen;
		
		//delete vechicle
		
		//delete button
		@FindBy(xpath = "//button[@aria-label='Delete MH-04-JK-5556']")
		public WebElement deleteVehicleButton;
		
		//yes delete button
		@FindBy(xpath = "//button[contains(text(),'Yes')]")
		public WebElement yesDeleteButton;
		
		//8.search vehicle
		@FindBy(xpath = "//span[contains(text(),'MH-04-JK-5514')]")
		public WebElement clicksearchedVehicle;
		
		//9.vehicle view screen
		@FindBy(xpath = "//h2[text()='MH-04-JK-5514']")
		public WebElement vehicleViewHeading;
		
		//vehicle view screen tab
		@FindBy(xpath = "//button[text()='Details']")
		public WebElement detailstab;
		
		@FindBy(xpath = "//button[contains(text(),'Assignments')]")
		public WebElement assignmentsTab;
		
		@FindBy(xpath = "//button[text()='Maintenance']")
		public WebElement maintenanceTab;
		
		//closeview screen
		@FindBy(xpath = "//button[@aria-label='Close vehicle details']")
		public WebElement closeVehicleViewButton;
		
		//view telematics button
		@FindBy(xpath = "//button[text()='View Telematics']")
		public WebElement viewTelematicsButton;
		
		//assign dispatch button
		@FindBy(xpath = "//button[text()='Assign Dispatch']")
		public WebElement assignDispatchButton;
		

		
 //-------------------------	

    //fleetManagement locators
 public void clickFleetManagement() {
	 elementUtils1.clickaftervisible(fleetManagementMenu);

}

 public boolean isFleetPageDisplayed() {
	 elementUtils1.explicitWaitVisible(fleetHeading);
	 return Elementutils1.isDisplayed(fleetHeading);
}

      //Add new fleet screen
 public void clickAddVehicle() {
	 elementUtils1.clickaftervisible(addVehicleButton);
}

 public boolean isAddVehicleScreenDisplayed() {
	 elementUtils1.explicitWaitVisible(addVehicleScreenTitle);
	 return Elementutils1.isDisplayed(addVehicleScreenTitle);
}

 public String getAddVehicleScreenTitle() {
	 elementUtils1.explicitWaitVisible(addVehicleScreenTitle);
	 return Elementutils1.getText(addVehicleScreenTitle);
}


 public void enterRegistrationNumber(String regNo) {
		elementUtils1.sendKeys1(registrationNumberField, regNo);
	}
 
 public void enterMakeModel(String makeModel) {
		elementUtils1.sendKeys1(makeModelField, makeModel);
	}
 
 public void selectFuelType(String fuelType) {
		if (fuelType.equals("Diesel")) {
			elementUtils1.clickaftervisible(dieselButton);
		} else if (fuelType.equals("CNG")) {
			elementUtils1.clickaftervisible(cngButton);
		} else if (fuelType.equals("Electric (EV)")) {
			elementUtils1.clickaftervisible(electricButton);
		}
	}
 
 public void enterPayloadCapacity(String payload) {
		elementUtils1.explicitWaitVisible(payloadCapacityField);
		elementUtils1.clearField(payloadCapacityField);
		payloadCapacityField.sendKeys(payload);
	}
 
 public void enterVolumetricCapacity(String volume) {
		elementUtils1.explicitWaitVisible(volumetricCapacityField);
		elementUtils1.clearField(volumetricCapacityField);
		volumetricCapacityField.sendKeys(volume);
	}
 
 public void selectBodyType(String bodyType) {
		elementUtils1.explicitWaitVisible(bodyTypeDropdown);
		elementUtils1.selectByVisibleText1(bodyTypeDropdown, bodyType);
	}
 
 public void enterTelematicsUnit(String obd) {
		elementUtils1.sendKeys1(obdtelematicsUnitField, obd);
	}
 
 public void enterOdometerReading(String odometer) {
		elementUtils1.explicitWaitVisible(odometerField);
		elementUtils1.clearField(odometerField);
		odometerField.sendKeys(odometer);
	}
 
 public void enterFuelCalibration(String fuelSoc) {
		elementUtils1.explicitWaitVisible(fuelLevelField);
		elementUtils1.clearField(fuelLevelField);
		fuelLevelField.sendKeys(fuelSoc);
	}
 
 public void selectAssignedDriver(String driver) {
		elementUtils1.explicitWaitVisible(assignedDriverDropdown);
		elementUtils1.selectByVisibleText1(assignedDriverDropdown, driver);
	}
 
 
 public String getpayloadCapacityerrormsg() {
		elementUtils1.explicitWaitVisible(greaterThanZeroMessage);
		return Elementutils1.getText(greaterThanZeroMessage);
	}
 
 public String getVolumetricErrorMessage() {
		elementUtils1.explicitWaitVisible(volumetricErrorMessage);
		return Elementutils1.getText(volumetricErrorMessage);
	}
 
 public String getNegativeErrorMessage() {
		elementUtils1.explicitWaitVisible(negativeErrorMessage);
		return Elementutils1.getText(negativeErrorMessage);
	}
 
	public void selectCorridor(String corridor) {
		elementUtils1.explicitWaitVisible(corridorDropdown);
		elementUtils1.selectByVisibleText1(corridorDropdown, corridor);
	}
	
	public void clickRegisterVehicle() {
		elementUtils1.clickaftervisible(registerVehicleButton);
	}
	
	public String getvehicleadd_successToastMsg() {
		elementUtils1.explicitWaitVisible(vehicleadd_successToast);
		return Elementutils1.getText(vehicleadd_successToast);
	}
	
	public String getRequiredErrorMessage() {
		elementUtils1.explicitWaitVisible(requiredErrorMessage);
		return Elementutils1.getText(requiredErrorMessage);
	}
	
	
	public String getVehicleMessage(String expectedResult) {

		if (expectedResult.equals("This field is required")) {
			return getRequiredErrorMessage();

		} else if (expectedResult.equals("Enter a value greater than 0")) {
			return getpayloadCapacityerrormsg();

		} else if (expectedResult.equals("Cannot be negative")) {
			return getNegativeErrorMessage();

		} else if (expectedResult.equals("Vehicle registered.")) {
			return getvehicleadd_successToastMsg();

		} else {
			return "Unknown expected result : " + expectedResult;
		}
	}
 
	//exportcsv
	public void exportcsvbutton() {
		elementUtils1.clickaftervisible(exportcsvButton);
	}
	
	
	public String getExportCsvToastMsg() {
		elementUtils1.explicitWaitVisible(exportCsvToast);
		return Elementutils1.getText(exportCsvToast);
	}
 
   
	
 //status filter buttons
	
	public void clickAllButton() {
		elementUtils1.clickaftervisible(allButton);
	}

	public void clickAvailableButton() {
		elementUtils1.clickaftervisible(availableButton);
	}

	public void clickAssignedButton() {
		elementUtils1.clickaftervisible(assignedButton);
	}

	public void clickOnRouteButton() {
		elementUtils1.clickaftervisible(onRouteButton);
	}

	public void clickDelayedButton() {
		elementUtils1.clickaftervisible(delayedButton);
	}

	public void clickMaintenanceButton() {
		elementUtils1.clickaftervisible(maintenanceButton);
	}

	public void clickOfflineButton() {
		elementUtils1.clickaftervisible(offlineButton);
	}
	
	//table rowcount
	public int getTableRowCount() {
		return vehicleRows.size();
	}	
	
	public void selectFiftyRowsPerPage() {
		elementUtils1.clickaftervisible(rowsPerPageDropdown);
		elementUtils1.clickaftervisible(fiftyOption); 
	}
	
	//page 1 button
	public void clickPageOne() {
		elementUtils1.clickaftervisible(pageOneButton);
	}
	
	//page 2 button
	public void clickPageTwo() {
		elementUtils1.clickaftervisible(pageTwoButton);
	}
	
	//next button
	public void clickNextButton() {
		elementUtils1.clickaftervisible(nextButton);
	}

	public boolean NextButtonEnabled() {
		return Elementutils1.isEnabled(nextButton);
	}
	
	
	//previous button
	public void clickPreviousButton() {
		elementUtils1.clickaftervisible(previousButton);
	}

	public boolean PreviousButtonEnabled() {
		return Elementutils1.isEnabled(previousButton);
	}
	

		//TableRowCount1
		public int countAllPageRecords() {
			//clickAllButton();

			int total = getTableRowCount();

			while (NextButtonEnabled()) {
				clickNextButton();
				total = total + getTableRowCount();
			}

			while (PreviousButtonEnabled()) {
				clickPreviousButton();
			}

			return total;
		} 
				
 
		//searchBox
		public void enterSearchText() {
			elementUtils1.sendKeys1(searchBox, "MH-04-JK-5514");
		}
		
		public boolean SearchedVehicleDisplayed() {
			elementUtils1.explicitWaitVisible(searchedVehicle); 
			return Elementutils1.isDisplayed(searchedVehicle);
		}
		
		public void enterModelSearchText() {
			elementUtils1.sendKeys1(searchBox, "Tata maximo");
		}
		
		public boolean SearchedModelDisplayed() {
			elementUtils1.explicitWaitVisible(searchedModel);
			return Elementutils1.isDisplayed(searchedModel);
		}
		
		
		public void enterDriverSearchText() {
			elementUtils1.sendKeys1(searchBox, "Sample 14");
		}

		public boolean SearchedDriverDisplayed() {
			elementUtils1.explicitWaitVisible(searchedDriver);
			return Elementutils1.isDisplayed(searchedDriver);
		}
		
		public void enterInvalidSearchText() {
			elementUtils1.sendKeys1(searchBox, "12356");
		}

		public boolean NoVehiclesMessageDisplayed() {
			elementUtils1.explicitWaitVisible(noVehiclesMessage);
			return Elementutils1.isDisplayed(noVehiclesMessage);
		}
		
		//powertraindropdown
		
		public void clickPowertrainDropdown() {
			elementUtils1.clickaftervisible(powertrainDropdown);
		}
		
		public void selectAllPowertrains() {
			elementUtils1.selectByVisibleText1(powertrainDropdown, "All Powertrains");
		}

		public void selectDiesel() {
			elementUtils1.selectByVisibleText1(powertrainDropdown, "Diesel");
		}

		public void selectCNG() {
			elementUtils1.selectByVisibleText1(powertrainDropdown, "CNG");
		}

		public void selectEV() {
			elementUtils1.selectByVisibleText1(powertrainDropdown, "EV");
		}
		
		
		//zone dropdown
		
		public void clickZoneDropdown() {
			elementUtils1.clickaftervisible(zoneDropdown);
		}

		public void selectAllHubZones() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "All Hub Zones");
		}

		public void selectThaneWest() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Thane West");
		}

		public void selectNaviMumbai() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Navi Mumbai");
		}

		public void selectNewDelhi() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "New Delhi");
		}

		public void selectKolkata() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Kolkata");
		}

		public void selectBengaluru() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Bengaluru");
		}

		public void selectHyderabad() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Hyderabad");
		}

		public void selectPune() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Pune");
		}

		public void selectBhiwandiHub() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Bhiwandi Hub");
		}

		public void selectBhiwandiCentralHub() {
			elementUtils1.selectByVisibleText1(zoneDropdown, "Bhiwandi central hub");
		}
		
		//edit vechicle
		public void clickEditVehicle() {
			elementUtils1.clickaftervisible(editVehicleButton);
		}
		
		//edit vechiclescreen
		public String getEditVehicleScreenTitle() {
			elementUtils1.explicitWaitVisible(editVehicleScreen);
			return Elementutils1.getText(editVehicleScreen);
		}
		
		//savechanges
		public void clickSaveChanges() {
			elementUtils1.clickaftervisible(saveChangesButton);
		}
		
		//edit vechicle fieds
		
		public void updateRegistrationNumber(String regNo) {
			elementUtils1.explicitWaitVisible(registrationNumberField);
			elementUtils1.clearField(registrationNumberField);
			registrationNumberField.sendKeys(regNo);
		}

	 public void updateMakeModel(String makeModel) {
			elementUtils1.explicitWaitVisible(makeModelField);
			elementUtils1.clearField(makeModelField);
			makeModelField.sendKeys(makeModel);
		}

	 public void updateTelematicsUnit(String obd) {
			elementUtils1.explicitWaitVisible(obdtelematicsUnitField);
			elementUtils1.clearField(obdtelematicsUnitField);
			obdtelematicsUnitField.sendKeys(obd);
		}
	 
	 
	 public void SearchTextforDelete() {
			elementUtils1.sendKeys1(searchBox, "MH-04-JK-5556");
		}
		
	 //delete button
	 
	 public void clickDeleteVehicle() {
			elementUtils1.clickaftervisible(deleteVehicleButton);
		}
	 public void clickYesDelete() {
			elementUtils1.clickaftervisible(yesDeleteButton);
		}
	 
	//search vehicle
	 
	 public void clickSearchedVehicle() {
			elementUtils1.clickaftervisible(clicksearchedVehicle);
		}
	 
	//vehicle viewscreen
	 
	 public String getVehicleViewHeading() {
			elementUtils1.explicitWaitVisible(vehicleViewHeading);
			return Elementutils1.getText(vehicleViewHeading);
			
		}
	 
	 //viewscreen tabs
	 
	 public void clickDetailsTab() {
			elementUtils1.clickaftervisible(detailstab);
		}

		public boolean DetailsTabDisplayed() {
			elementUtils1.explicitWaitVisible(detailstab);
			return Elementutils1.isDisplayed(detailstab);
		}

		public void clickAssignmentsTab() {
			elementUtils1.clickaftervisible(assignmentsTab);
		}

		public boolean AssignmentsTabDisplayed() {
			elementUtils1.explicitWaitVisible(assignmentsTab);
			return Elementutils1.isDisplayed(assignmentsTab);
		}

		public void clickMaintenanceTab() {
			elementUtils1.clickaftervisible(maintenanceTab);
		}

		public boolean MaintenanceTabDisplayed() {
			elementUtils1.explicitWaitVisible(maintenanceTab);
			return Elementutils1.isDisplayed(maintenanceTab);
		}
		
		//closeview screen
		
		public void clickCloseVehicleView() {
			elementUtils1.clickaftervisible(closeVehicleViewButton);
		}
		
		//viewTelematicsButton
		public boolean ViewTelematicsButtonEnabled() {
			elementUtils1.explicitWaitVisible(viewTelematicsButton);
			return Elementutils1.isEnabled(viewTelematicsButton);
		}
		
		//assigndispatchbutton
		public boolean AssignDispatchButtonEnabled() {
			elementUtils1.explicitWaitVisible(assignDispatchButton);
			return Elementutils1.isEnabled(assignDispatchButton);
		}
		
		//PageDropdow
		public void clickRowsPerPageDropdown() {
			elementUtils1.clickaftervisible(rowsPerPageDropdown);
		}
		
		public void selectTenRowsPerPage() {
			elementUtils1.selectByVisibleText1(rowsPerPageDropdown, "10");
		}

		public void selectTwentyFiveRowsPerPage() {
			elementUtils1.selectByVisibleText1(rowsPerPageDropdown, "25");
		}
		
		public void selectFiftyRowsPerPage1() {
			elementUtils1.selectByVisibleText1(rowsPerPageDropdown, "50");
		}
		
		//table loads
		public int TableRowCountAfterLoad() {
			elementUtils1.waitForAllVisible(vehicleRows);
			return vehicleRows.size();
		}

		}


		

 


