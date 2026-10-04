package weather;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import weather.model.Location;
import weather.model.WeatherData;
import weather.service.WeatherService;
import weather.provider.WeatherDataProvider;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Starter test file.
 *
 * Final requirement: at least 8 meaningful JUnit test methods in this file.
 * Replace/remove this placeholder as you implement the project.
 */
class WeatherServiceTest {
    private WeatherService service;

    private WeatherData reading(String city, double temp, double wind){
        Location location = new Location(city, "0", "0");
        return new WeatherData(location, temp, temp, 50.0, wind);
    }

    @BeforeEach
    void setUp(){
        FixedWeatherProvider provider = new FixedWeatherProvider(List.of(
                reading("Chicago", 65.0, 5.0),
                reading("Los Angeles", 75.0, 15.0),
                reading("New York", 55.0, 7.0)));
        service = new WeatherService(provider);
    }

//    @Test
//    void getCurrentTest() {
//        Location test = new Location("Chicago", "41.85", "-87.65");
//        WeatherData weather = new WeatherData(test, 50.0, 56.0, 40.0, 5.0);
//    }
    @Test
    void getLocationTest(){
        assertEquals(3, service.getLocations().size());
    }

    @Test
    void findLocationsKnown(){
        assertEquals("Chicago", service.findLocation("Chicago").city());
    }

    @Test
    void findLocationsUnknown(){
        assertThrows(IllegalArgumentException.class,
                () -> service.findLocation("NonexistingCity"));
    }

    @Test
    void getCurrentKnown(){
        WeatherData result = service.getCurrent("Chicago");
        assertEquals(65.0, result.tempF(), 0.01);
    }

    @Test
    void getCurrentUnknown(){
        assertThrows(IllegalArgumentException.class,
                () -> service.getCurrent("NonexistingCity"));
    }

    @Test
    void getCurrentProviderFail(){
        WeatherService empty = new WeatherService(new FixedWeatherProvider(List.of()));
        assertThrows(RuntimeException.class,
                () -> empty.getCurrent("Chicago"));
    }

    @Test
    void summarizeTest(){
        String result = service.summarize("Chicago");
        assertTrue(result.contains("Chicago"));
        assertTrue(result.contains("65.0"));
    }

    @Test
    void compareWarmerTest(){
        String result = service.compare("Chicago", "New York");
        assertTrue(result.contains("Chicago has a warmer temperature"));
    }

    @Test
    void compareSecondCityWarmer(){
        String result = service.compare("New York", "Chiago");
        assertTrue(result.contains("Chicago has a warmer temperature"));
    }

    @Test
    void compareEqualTemp(){
        FixedWeatherProvider sameTemp = new FixedWeatherProvider(List.of(
                reading("Chicago", 50.0, 5.0),
                reading("New York", 50.0, 7.0)
        ));
        WeatherService sameService = new WeatherService(sameTemp);
        String result = sameService.compare("Chicago", "New York");

        assertTrue(result.contains("have the same temperature"));
    }

    @Test
    void strongestWindTest(){
        WeatherData result = service.strongestWind();
        assertEquals("Los Angeles", result.location().city());
    }

    @Test
    void strongestWindEmpty(){
        WeatherService empty = new WeatherService(new FixedWeatherProvider(List.of()));
        assertThrows(RuntimeException.class,
                () -> empty.strongestWind());
    }


}

class FixedWeatherProvider implements WeatherDataProvider {
    private List<WeatherData> readings;

    public FixedWeatherProvider(List<WeatherData> readings) {
        this.readings = readings;
    }

    @Override
    public WeatherData getCurrentWeather(Location location) {
        for (WeatherData data : readings) {
            if (data.location().city().equals(location.city())) {
                return data;
            }
        }
        throw new RuntimeException("Test data error for " + location.city());
    }
}