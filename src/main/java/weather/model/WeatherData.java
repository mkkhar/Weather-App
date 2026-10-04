package weather.model;

import java.util.List;

//public class WeatherData {
//    private List<Location> locations = List.of(
//            new Location("Chicago", "41.85", "-87.65"),
//            new Location("Los Angeles", "34.05", "-118.24"),
//            new Location("New York", "40.71", "-74.01")
//    );
//
//    public WeatherData() {}
//
//    public WeatherData(Location name) {
//        this.locations.add(new Location(name.city(), name.lat(), name.lon()));
//    }
//
//    public void addLocation (Location name) {
//        this.locations.add(name);
//    }
//
//    public Location getLocation(String name) {
//        for (Location location : this.locations) {
//            if (location.city().equals(name)) {
//                return location;
//            }
//        }
//        return null;
//    }
//
//    public List<Location> getList () {
//        return this.locations;
//    }
//
//}

public record WeatherData(Location location, double tempF, double apparentTempF, double humidityPercent, double windSpeed){}
