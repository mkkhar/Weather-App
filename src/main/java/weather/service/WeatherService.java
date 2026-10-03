package weather.service;
import weather.model.WeatherData;
import weather.provider.WeatherDataProvider;
import weather.model.Location;

import java.util.ArrayList;
import java.util.List;

public class WeatherService {
    private final WeatherDataProvider provider;
    private final List<Location> locations;
    public WeatherService(WeatherDataProvider providedData) {
        this.provider = providedData;
        this.locations = new ArrayList<>();
        this.locations.add(new Location("Chicago", "41.85", "-87.65"));
        this.locations.add(new Location("Los Angeles", "34.05", "-118.24"));
        this.locations.add(new Location("New York", "40.71", "-74.01"));
    }

    public List<Location> getLocations(){
        return locations;
    }

    public Location findLocation(String name){
        for(Location loc : locations){
            if(loc.city().equals(name)){
                return loc;
            }

        }
        throw new IllegalArgumentException("Error Unknown Location: " + name);
    }

    public WeatherData getCurrent(String name){
        Location location = findLocation(name);
        return provider.getCurrentWeather(location);
    }
}
