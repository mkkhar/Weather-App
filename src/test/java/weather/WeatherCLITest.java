package weather;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import weather.cli.WeatherCLI;
import weather.model.Location;
import weather.model.WeatherData;
import weather.provider.OpenMeteoWeatherProvider;
import weather.provider.WeatherDataProvider;
import weather.service.WeatherService;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Starter test file.
 *
 * Final requirement: at least 5 meaningful JUnit test methods in this file.
 * Replace/remove this placeholder as you implement the project.
 */
class WeatherCLITest {

    private WeatherCLI cli;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    private WeatherService service;

    private WeatherData reading(String city, double temp, double wind){
        Location location = new Location(city, "0", "0");
        return new WeatherData(location, temp, temp, 50.0, wind);
    }

    @BeforeEach
    void setup() {
        FixedWeatherProvider provider = new FixedWeatherProvider(List.of(
                reading("Chicago", 65.0, 5.0),
                reading("Los Angeles", 75.0, 15.0),
                reading("New York", 55.0, 7.0)));
        service = new WeatherService(provider);
        cli = new WeatherCLI(service);
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void teardown() {
        System.setOut(originalOut);
    }

    @Test
    void helpFunc() {

        cli.help();

        String expected = "help — Display the available commands and their syntax.\n" +
                "locations — Display the locations currently known by the application.\n" +
                "strongest — Display the location with the strongest wind out of currently known locations.\n" +
                "current <location> — Display the location, current temperature,feels like temperature and humidity.\n" +
                "compare <location1> <location2> — Compare current weather for two locations.\n" +
                "summary <location> — Produce a readable sentence or short paragraph summarizing current conditions.\n" +
                "quit — Exit the application cleanly.\n";

        assertEquals(expected, output.toString().replace("\r\n", "\n"));
    }

   @Test
    void locationsFunc() {
        cli.locations();

        String expected = "Chicago (41.85, -87.65)\n" +
                "Los Angeles (34.05, -118.24)\n" +
                "New York (40.71, -74.01)\n";

        assertEquals(expected, output.toString().replace("\r\n", "\n"));
    }

    @Test
    void currentFunc() {
        String[] input = {"current", "Chicago"};
        cli.current(input);

        String expected = "Chicago\n" +
                "Current temperature: 65.0\n" +
                "Feels like: 65.0\n" +
                "Humidity Percent: 50.0\n";

        assertEquals(expected, output.toString().replace("\r\n", "\n"));
    }

    @Test
    void compareFunc() {
        String[] input = {"compare", "Chicago", "New", "York"};
        cli.compare(input);

        String expected = "The temperature in Chicago is 65.0 °F with 50.0% humidity and wind at 5.0 mph.\n" +
                "The temperature in New York is 55.0 °F with 50.0% humidity and wind at 7.0 mph.\n" +
                "Chicago has a warmer temperature \n";

        assertEquals(expected, output.toString().replace("\r\n", "\n"));
    }

    @Test
    void summaryFunc() {
        String[] input = {"summary", "Los", "Angeles"};
        cli.summary(input);

        String expected = "The temperature in Los Angeles is 75.0 °F, but feels like 75.0 °F.\n" +
                "The humidity is 50.0 % and the wind speed is 15.0 mph.\n" +
                "Make sure to dress accordingly!\n";

        assertEquals(expected, output.toString().replace("\r\n", "\n"));
    }

    @Test
    void strongestFunc() {
        cli.strongest();

        String expected = "Today the strongest wind is at Los Angeles.\n";

        assertEquals(expected, output.toString().replace("\r\n", "\n"));
    }
}
