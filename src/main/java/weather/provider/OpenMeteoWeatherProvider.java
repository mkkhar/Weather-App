package weather.provider;

import weather.model.Location;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import static java.lang.IO.println;

public class OpenMeteoWeatherProvider {

    private List<HttpResponse<String>> responses;

    public OpenMeteoWeatherProvider(List<Location> locations) {
        getResponse(locations);
    }

    public List<HttpResponse<String>> getList() {
        return this.responses;
    }

    public void getResponse(List<Location> locations) {
        try (HttpClient client = HttpClient.newHttpClient()) {
            for (Location target : locations) {
                String url = "https://api.open-meteo.com/v1/forecast?latitude=" + target.lat()
                        + "&longitude=" + target.lon()
                        + "&current=temperature_2m&temperature_unit=fahrenheit";

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .build();

                HttpResponse<String> response =
                        client.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() == 200) {
                    //I am trying to save responses into a list so we can iterate through
                    //them later in WeatherData provider
                    this.responses.add(response);
                    //double temp = parseTemperature(response.body());
                    //renderBar(target.city(), temp);
                } else {
                    println("⚠️ " + target.city()
                            + " API Error: Code " + response.statusCode());
                }
            }
        } catch (Exception e) {
            println("❌ Operational Error: " + e.getMessage());
        }
    }

}
