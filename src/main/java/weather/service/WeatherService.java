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

    public Location findLocation(String city){
        for(Location loc : locations){
            if(loc.city().equals(city)){
                return loc;
            }
        }
        return null;
        //throw new IllegalArgumentException("Error Unknown Location: " + city);
    }

    public WeatherData getCurrent(String city){
        Location location = findLocation(city);
        if (location == null) {
            throw new IllegalArgumentException("Error Unknown Location: " + city);
        }
        return provider.getCurrentWeather(location);
    }

    public List<Location> getAllLocations() {
        return this.locations;
    }

    public WeatherData strongestWind(){
        WeatherData strongestWind = null;
        for(Location loc : locations){
            WeatherData data = provider.getCurrentWeather(loc);
            if(strongestWind == null || data.windSpeed() > strongestWind.windSpeed()){
                strongestWind = data;
            }
        }
        return strongestWind;
    }

    public String summarize(String city){
        WeatherData data = getCurrent(city);
        return "The temperature in " + data.location().city() + " is "
                + data.tempF() + " °F, but feels like "
                + data.apparentTempF() + " °F.\nThe humidity is "
                + data.humidityPercent() + " % and the wind speed is "
                + data.windSpeed() + " mph.\nMake sure to dress accordingly!";
    }

    public String compare(String cityA, String cityB){
        WeatherData a = getCurrent(cityA);
        WeatherData b = getCurrent(cityB);

        String tempWarm;
        if(a.tempF() > b.tempF()){
            tempWarm = a.location().city() + " has a warmer temperature ";
        } else if (a.tempF() < b.tempF()) {
            tempWarm = b.location().city() + " has a warmer temperature ";
        }else{
            tempWarm = a.location().city() + " and " + b.location().city() + " have the same temperature.";
        }

        return "The temperature in " + a.location().city() + " is " + a.tempF() + " °F with "
                + a.humidityPercent() + "% humidity and wind at "
                + a.windSpeed() + " mph.\n"
                + "The temperature in " + b.location().city() + " is " + b.tempF() + " °F with "
                + b.humidityPercent() + "% humidity and wind at "
                + b.windSpeed() + " mph.\n" + tempWarm;
    }
}
