# CS 342 Weather Information Service 

This is a Maven project written in Java 25. It's a command line weather application
that gets the current weather conditions from the Open Meteo Forecast API. We created
separate 'model', 'provider', 'service', and 'cli' packages by refactoring 'Main.java'.
Each package has one job and the weather logic can be tested without Internet connection.
It is a fully functioning weather application where the user can summarize, compare, or get
the strongest wind between 2 cities.

## Team Members

- Manasvi Sharma
- Mika Kharoshka

## Requirements

- Java 25
- Maven
- JUnit Jupiter

## Running the Application

Compile then run 'Main'

```bash
mvn compile
java -cp target/classes weather.Main
```

Type these commands at the 'weather>' prompt:

```
help
locations
current Chicago
current "Los Angeles"
compare Chicago "New York"
summary Chicago
strongestwind
quit
```

Location names with a space go in quotes so they are read as one name. 
Use locations Chicago, New York, and Los Angeles! Running the program
also needs an Internet Connection to send a real HTTP request.

To run from IntelliJ: open the project folder that has 'pom.xml' and 
import it as a Maven project, set the prohect SDK to JDK 25, then open
'Main.java' and click the green arrow next to the 'main' command

## Run tests

```bash
mvn test
```

This compiles 'src/main' and 'src/test' and runs every JUnit Jupiter test.
The tests themselves don't need an Internet connection and don't contact Open Meteo.
The first Maven run does download JUnit and the Maven plugins, so that one needs a connection.

To run from IntelliJ: press the 'm' on the tool window to open maven, click on 'Lifecycle'
to expand it and double click 'test'. A green BUILD SUCCESS means all tests passed.

## Design

The code is organized into packages under 'src/main/java/weather':
```
weather
    Main.java
    cli
        WeatherCLI.java
    model
        Location.java
        WeatherData.java
    provider
        WeatherDataProvider.java
        OpenMeteoWeatherProvider.java
    service
        WeatherService.java
```

The tests are in 'WeatherServiceTest.java' and 'WeatherCLITest.java'

**Model ('weather.model')**

Both classes are records so they only hold data:
```java
public record Location(String city, String lat, String lon){}

public record WeatherData(Location location, double tempF,
                          double apparentTempF, double humidityPercent, double windSpeed) {}

```

## Required organization

The directories for `model`, `provider`, `service`, and `cli` are already included.
Refactor the starter `Main.java` into the required architecture described in the project assignment.

The starter code intentionally remains tightly coupled. Do not treat its current organization as the desired final design.

## Unit-test minimums

- `WeatherServiceTest.java`: at least 8 meaningful JUnit tests
- `WeatherCLITest.java`: at least 5 meaningful JUnit tests

The final unit tests must not depend on a live Internet connection or make real requests to Open-Meteo.

## Weather API documentation

https://open-meteo.com/en/docs
