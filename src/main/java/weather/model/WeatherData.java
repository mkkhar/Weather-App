package weather.model;

import java.util.List;

public class WeatherData {
    private List<Location> locations;

    public WeatherData() {
        this.locations.add(new Location("Chicago", "41.85", "-87.65"));
        this.locations.add(new Location("Los Angeles", "34.05", "-118.24"));
        this.locations.add(new Location("New York", "40.71", "-74.01"));
    }

    public void addLocation (Location name) {
        this.locations.add(name);
    }
}
