

## Requirement
Modelling robotic exploration of a 2d space. 

See PDF (Not included in repo)

## Build and run
The project is written in java and uses maven for dependency management. 
'mvn package' can be used to create a runnable jar file
It takes one argument, the file of robot instructions. 
For example

java -jar target/robot-programming-0.0.1-SNAPSHOT.jar src/test/resources/instructions.txt 

## Logging
Logback is used as a logger. Switching it to debug will print out 2d representations of the space. See logback.xml.


## Main components

- Exploration Grid for robots modelled as a 2d int array

- File ingestion and validation

### Testing
There are tests to cover grid creation and robot movement
There are separate tests for the file parsing and checking of input validation. 


## Decisions
The robot instructions are consumed in a simple way, the brief does not indicate what future actions would be, therefore the most straightforward processing of characters has been implemented. 
Minimal packages/dependencies chosen for this implementation.

The validation on size of grid/instuctions is being done at the file parsing stage for simplicity. There may be other approaches if other interfaces are required for the application. 

## Next steps
- More tailored exceptions could be added. 
- Further work and tests could be used around the file parsing. 
- Include much larger files for test
- Include other erroneous characters
- Outputs only go to standard out at the moment. 
