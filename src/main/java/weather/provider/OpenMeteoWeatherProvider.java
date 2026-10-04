package weather.provider;

import weather.model.Location;
import weather.model.WeatherData;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OpenMeteoWeatherProvider implements WeatherDataProvider {

    @Override
    public WeatherData getCurrentWeather(Location location) {
        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + location.lat()
                + "&longitude=" + location.lon()
                + "&current=temperature_2m,apparent_temperature,relative_humidity_2m,wind_speed_10m"
                + "&temperature_unit=fahrenheit&wind_speed_unit=mph";

        HttpResponse<String> response;
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException("Could not reach Open Meteo: " + e.getMessage());
        }

        if (response.statusCode() != 200) {
            throw new RuntimeException("Open Meteo returned status "
                    + response.statusCode() + " for " + location.city());
        }

        String json = response.body();
        double temp = getNumber(json, "temperature_2m");
        double apparent = getNumber(json, "apparent_temperature");
        double humidity = getNumber(json, "relative_humidity_2m");
        double wind = getNumber(json, "wind_speed_10m");

        if (humidity < 0 || humidity > 100) {
            throw new RuntimeException("Invalid humidity value: " + humidity);
        }
        if (wind < 0) {
            throw new RuntimeException("Invalid wind speed value: " + wind);
        }

        return new WeatherData(location, temp, apparent, humidity, wind);
    }

    private double getNumber(String json, String field) {
        Pattern pattern = Pattern.compile("\"" + field + "\":\\s*(-?[0-9.]+)");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        throw new RuntimeException("Missing field in response: " + field);
    }
}

//import static java.lang.IO.println;
//
//public class OpenMeteoWeatherProvider {
//
//    private List<HttpResponse<String>> responses;
//
//    public OpenMeteoWeatherProvider(List<Location> locations) {
//        getResponse(locations);
//    }
//
//    public List<HttpResponse<String>> getList() {
//        return this.responses;
//    }
//
//    public void getResponse(List<Location> locations) {
//        try (HttpClient client = HttpClient.newHttpClient()) {
//            for (Location target : locations) {
//                String url = "https://api.open-meteo.com/v1/forecast?latitude=" + target.lat()
//                        + "&longitude=" + target.lon()
//                        + "&current=temperature_2m&temperature_unit=fahrenheit";
//
//                HttpRequest request = HttpRequest.newBuilder()
//                        .uri(URI.create(url))
//                        .GET()
//                        .build();
//
//                HttpResponse<String> response =
//                        client.send(request, HttpResponse.BodyHandlers.ofString());
//
//                if (response.statusCode() == 200) {
//                    //I am trying to save responses into a list so we can iterate through
//                    //them later in WeatherData provider
//                    this.responses.add(response);
//                    //double temp = parseTemperature(response.body());
//                    //renderBar(target.city(), temp);
//                } else {
//                    println("⚠️ " + target.city()
//                            + " API Error: Code " + response.statusCode());
//                }
//            }
//        } catch (Exception e) {
//            println("❌ Operational Error: " + e.getMessage());
//        }
//    }
//
//}
