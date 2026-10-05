package weather.model;

public record WeatherData(Location location, double tempF, double apparentTempF, double humidityPercent, double windSpeed){}
