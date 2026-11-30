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

## Demo
<img width="609" height="234" alt="Screenshot 2026-11-29 212725" src="https://github.com/user-attachments/assets/77161606-fde5-4ecf-81e0-1ff6cc84e421" />

## Additional Feature

**Strongest wind.** 'WeatherService.strongestWind()' asks the provider for the weather at the known locations and
returns the 'WeatherData' that has the highest 'windSpeed()'. That object that's returned also has the location,
so the CLI can show which city it is. If the two cities have the same wind speed then the first one in the list is returned.
The method itself calls only the 'WeatherDataProvider' interface so it works with both the real provider and the 
'FixedWeatherProvider' in tests. If any location isn't able to load then the exception is passed so the failure can be
shown.

## Weather API documentation

https://open-meteo.com/en/docs

## Design Reflection Questions
**1. What responsibilities were combined in the original starter code that you separated during refactoring?**

In the original starter code Main had everything. It handeled the list of locations, sending HTTP requests,
parsing the JSON response, and running the program in just one file. We decided to separate these responsibilities 
into different packages. The location data and weather data are model records, HTTP and parsing are in the provider,
the actual weather logic is in the service and the input and displaying are located in the CLI. The Main now just
calls everything and connects it together.

**2. How does programming to WeatherDataProvider make the program easier to change?**

WeatherDataProvider makes the program easier to change because the service and CLI only depend on the interface so they
don't really care where the actual weather data comes from. For actual changes we can write a new class that implements
the interface and just change one line in Main so nothing else has to be updated.

**3. How does dependency injection make WeatherService easier to test?**

Dependency injection makes WeatherService easier to test because the provider is passed into the constructor so a test 
can hand the service the FixedWeatherProvider. This allows more control on what weather it returns and we can make it fail
on purpose which makes it easier to test.

**4. Why should unit tests avoid depending on the live weather API?**

Unit tests should avoid depending on the live weather API because a live API needs an internet connection and returns different
numbers at different times so the tests can pass or fail not because it's working but because of external factors. Fixed data
helps testing be easier to repeat where we can know the answer based on if what we are testing is actually working or not.

**5. If the current weather API were replaced with a completely different provider, which parts of your application would need to change? Which parts should not need to change?**

Only the provider would need to change because we would need a new class to implement 'WeatherDataProvider' and the line in 
Main that creates it. The model records, WeatherService, WeatherCLI and the tests would not need to change because they depend on the interface.
