# Parking Lot Manager

## Project Description
This project will entail the development of software that manages college parking permits and maintains a database of employees,
students, cars, parking areas, and assigned permits. This is to facilitate the tracking of parking patterns as well as the
management of parking violations and permits.

## Team members
- Matthew Hobden
- TJ Harrison
- Sean Diep
- James Donlon
- Tau Duelz

## How to install
The program runs within IntelliJ, and should function on any platform that is capable of running IntelliJ, 
the program will run within both a Windows and Mac environment on IntelliJ. It must be set up with a jar 
file in its class path to manage the database.
The jar file (sqlite-jdbc-3.43.0.0.jar) is included in the programs GIT Repo
Steps:
1. Clone the git repo for the project into a project on intelliJ
2. Click on Project Structure in the file menu and navigate to Modules
3. In Modules click Dependencies 
4. With in Dependencies click the (+)
5. Navigate to the location of the jar file from git downloaded on your system, select and add it.

Note: The development version of the program includes a test class. This requires Junit4 to be in the class path of the program 
      you can add the junit4 jar file following steps 1-5 above or click on the red "Test" word in the test file and select add Junit4 
      to class path and IntelliJ will add it for you.  

## How to execute
Once set up with the jar file in its class path the program runs by pressing the run button on intelliJ
while you are on the ParkingDriver tab.


## How to Interact
1. Open the application.
2. Go to the settings tab to configure the number of lots, their capacity, and status.
3. Go to the add vehicles page to add a vehicle.
4. Go to the violations tab and configure violation levels.
5. Go to the permits page to manage, create, and delete permits.
