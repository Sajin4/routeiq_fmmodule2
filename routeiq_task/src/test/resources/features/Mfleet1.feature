 Feature: Fleet Module

  Background:
      Given user is on the RouteIQ login page
      When user logs in with valid credentials
      And user selects the Hub
      And user clicks the Launch Operation Dashboard button
    
  @Fleetpage  
Scenario: User navigates to the Fleet page from the Fleet Management module
    When the user clicks on the Fleet Management module
    Then the Fleet page should be displayed
    
    @Addnewfleetscreen
    Scenario: Open Add new fleet vehicle screen 
    When the user clicks on the Fleet Management module
    And user clicks the Add vehicle button
    Then Add new fleet vehicle screen should be displayed
   
   @Addnewvehicle
   Scenario Outline: Add a new fleet vehicle with valid and invalid details
    When the user clicks on the Fleet Management module
    And user clicks the Add vehicle button
    And the user enters registration number "<regNo>"
    And the user enters make and model class "<makeModel>"
    And the user selects fuel type "<fuelType>"
    And the user enters payload capacity "<payload>"
    And the user enters volumetric capacity "<volume>"
    And the user selects body type "<bodyType>"
    And the user enters OBD-II telematics unit "<obd>"
    And the user enters initial odometer reading "<odometer>"
    And the user enters fuel calibration "<fuelSoc>"
    And the user selects assigned primary driver "<driver>"
    And the user selects authorized operating corridor "<corridor>"
    And the user clicks the Register and activate vehicle button
    Then the "<expectedResult>" message should be displayed

    Examples:
      | regNo         | makeModel       | fuelType | payload | volume | bodyType      | obd            | odometer | fuelSoc | driver | corridor  | expectedResult                  |
      |               | Eicher Pro 2051 | Diesel   | 20      | 30     | Dry Van       | OBD-IN-88914-C | 20       | 53      | Sample 15  | New Delhi | This field is required          |
      | MH-04-JK-5514 |                 | Diesel   | 20      | 30     | Dry Van       | OBD-IN-88914-C | 20       | 53      | Sample 15  | New Delhi | This field is required          |
      | MH-04-JK-5514 | Eicher Pro 2051 | CNG      | 20      | 30     | Refrigerated  |                | 20       | 53      | Sample 15  | New Delhi | This field is required          |
      | MH-04-JK-5514 | Eicher Pro 2051 | Diesel   |         | 30     | Dry Van       | OBD-IN-88914-C | 20       | 53      | Sample 15  | New Delhi | Enter a value greater than 0 |
      | MH-04-JK-5514 | Eicher Pro 2051 | Diesel   | 20      |        | Dry Van       | OBD-IN-88914-C | 20       | 53      | Sample 15      | New Delhi | Enter a value greater than 0 |
      | MH-04-JK-5514 | Eicher Pro 2051 | Diesel   | -2      | 30     | Dry Van       | OBD-IN-88914-C | 20       | 53      | Sample 15  | Pune | Cannot be negative              |
      | MH-04-JK-5514 | Eicher Pro 2051 | Diesel   | 20      |    -3  | Dry Van       | OBD-IN-88914-C | 20       | 53      | Sample 15  | New Delhi | Cannot be negative              |
      | MH-04-JK-5514 | Eicher Pro 2051 | Diesel   | 20      | 30     | Dry Van       | OBD-IN-88914-C   | -5        | 53   | Sample 15      | New Delhi | Cannot be negative          |
      | MH-04-JK-5514 | Eicher Pro 2051 | Diesel   | 20      | 30     | Dry Van       | OBD-IN-88914-C   | 20        | -10  | Sample 15      | New Delhi | Cannot be negative |
      |               |                 | Diesel    |         |        |  Dry Van       |                |           |         | Unassigned |   + Add corridor  | This field is required |
      | MH-04-JK-5514 | Eicher Pro 2051 | Diesel   | 20      | 30     | Dry Van       | OBD-IN-88914-C   | 20        | 53   | Sample 15      | New Delhi | Vehicle registered. |
      
      
    @ExportCSV
   Scenario: Export the fleet list as a CSV file
    When the user clicks on the Fleet Management module
    And user clicks the Export CSV button
    Then the CSV file should be downloaded
    
    
     @StatusFilter
  Scenario: Filter the Fleet table using all the status filter buttons
    When the user clicks on the Fleet Management module
    And user clicks the All status filter button
    Then only All related vehicles should be displayed in the Fleet table
    When user clicks the Available status filter button
    Then only Available related vehicles should be displayed in the Fleet table
    When user clicks the Assigned status filter button
    Then only Assigned related vehicles should be displayed in the Fleet table
    When user clicks the On route status filter button
    Then only On route related vehicles should be displayed in the Fleet table
    When user clicks the Delayed status filter button
    Then only Delayed related vehicles should be displayed in the Fleet table
    When user clicks the Maintenance status filter button
    Then only Maintenance related vehicles should be displayed in the Fleet table
    When user clicks the Offline status filter button
    Then only Offline related vehicles should be displayed in the Fleet table
   
    
     @SearchFilter
  Scenario: Search the Fleet table with valid and invalid values
    When the user clicks on the Fleet Management module
    And user enters a valid registration number in the search box
    Then only the searched registration number vehicles should be displayed in the Fleet table
    And user enters a valid model in the search box
    Then only the searched model vehicles should be displayed in the Fleet table
    And user enters a valid driver name in the search box
    Then only the searched driver vehicles should be displayed in the Fleet table
    And user enters an invalid value in the search box
    Then no vehicles should be displayed in the Fleet table
    
     @PowertrainFilter
  Scenario: Filter the Fleet table using the powertrain filter dropdown
    When the user clicks on the Fleet Management module
    When user clicks the powertrain filter dropdown
    And user selects All Powertrains in the powertrain dropdown
    Then All Powertrains related vehicles should be displayed in the Fleet table
    And user selects Diesel in the powertrain dropdown
    Then Diesel related vehicles should be displayed in the Fleet table
    And user selects CNG in the powertrain dropdown
    Then CNG related vehicles should be displayed in the Fleet table
    And user selects EV in the powertrain dropdown
    Then EV related vehicles should be displayed in the Fleet table
    
    
     @ZoneFilter
  Scenario: Filter the Fleet table using the zone filter dropdown
    When the user clicks on the Fleet Management module
    And  user clicks the zone filter dropdown
    When user selects All Hub Zones in the zone dropdown
    Then All Hub Zones related vehicles should be displayed in the Fleet table
    When user selects Thane West in the zone dropdown
    Then Thane West related vehicles should be displayed in the Fleet table
    When user selects Navi Mumbai in the zone dropdown
    Then Navi Mumbai related vehicles should be displayed in the Fleet table
    When user selects New Delhi in the zone dropdown
    Then New Delhi related vehicles should be displayed in the Fleet table
    When user selects Kolkata in the zone dropdown
    Then Kolkata related vehicles should be displayed in the Fleet table
    When user selects Bengaluru in the zone dropdown
    Then Bengaluru related vehicles should be displayed in the Fleet table
    When user selects Hyderabad in the zone dropdown
    Then Hyderabad related vehicles should be displayed in the Fleet table
    When user selects Pune in the zone dropdown
    Then Pune related vehicles should be displayed in the Fleet table
    When user selects Bhiwandi Hub in the zone dropdown
    Then Bhiwandi Hub related vehicles should be displayed in the Fleet table
    When user selects Bhiwandi central hub in the zone dropdown
    Then Bhiwandi central hub related vehicles should be displayed in the Fleet table
    
    
    @EditVehicle
    Scenario: Edit a vehicle and verify the update notification
    When the user clicks on the Fleet Management module
    When user searches for the registration number in the search box
    And user clicks the Edit option for the concerned vehicle
    Then the Edit vehicle screen should be displayed
    When user updates the Registration Number field
    And user updates the Make & Model field
    And user updates the Fuel Type field
    And user updates the Payload Capacity field
    And user updates the OBD-II Telematics Unit field
    And user clicks the Save button
    Then vehicle updated successfully notification should be displayed
    
    @DeleteVehicle
    Scenario: Delete a vehicle from the table
    When the user clicks on the Fleet Management module
    And user searches for the vehicle to delete in the search box
    And user clicks the Delete option for the searched vehicle
    And user clicks Yes delete on the confirm delete screen
    Then vehicle deleted successfully notification should be displayed
    
     @VehicleViewScreen
    Scenario: Open the vehicle view screen
    When the user clicks on the Fleet Management module
    And user clicks a vehicle in the Fleet table
    Then the vehicle view screen should be displayed for the concerned vehicle
    When user clicks the second, third and first tabs in the vehicle view screen
    Then the concerned tab details should be displayed
    When user clicks the close icon on the vehicle view screen
    Then the vehicle view screen should be closed
      
    @RowsPerPage
  Scenario: Verify the Fleet table record count for page option
    When the user clicks on the Fleet Management module
    And user clicks the Rows per page dropdown
    And user selects ten in the Rows per page dropdown
    Then the Fleet table record count should not be more than ten
    And user selects twentyfive in the Rows per page dropdown
    Then the Fleet table record count should not be more than twentyfive
    And user selects fifty in the Rows per page dropdown
    Then the Fleet table record count should not be more than fifty
      
      
