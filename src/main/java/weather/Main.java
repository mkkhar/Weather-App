package weather;

//import weather.cli.WeatherCLI;
import weather.model.Location;
import weather.model.WeatherData;
import weather.provider.OpenMeteoWeatherProvider;
import weather.provider.WeatherDataProvider;
import weather.service.WeatherService;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.IO.println;

// STARTER CODE:
// This class intentionally contains several responsibilities.
// Refactor it into the required model, provider, service, and CLI packages.

//record TargetLocation(String city, String lat, String lon) {}

//For Manasvi: I changed this record for Location.java record since this is where
//it's required in project description
public class Main {

    public static void main(String[] args) {

        WeatherDataProvider provider = new OpenMeteoWeatherProvider();
        WeatherService service = new WeatherService(provider);
        //WeatherCLI cli = new WeatherCLI(service);
        //cli.run();





//        println("🌤️ Initializing Real-Time Multi-City Weather Service...");

        //Mika: commented out starter code to try my class implementation
        //List<Location> locations = List.of(
        //        new Location("Chicago", "41.85", "-87.65"),
        //        new Location("Los Angeles", "34.05", "-118.24"),
        //        new Location("New York", "40.71", "-74.01")
        //);

        /* NOT STARTER just old code */
//        WeatherData locations = new WeatherData();
//
//        OpenMeteoWeatherProvider response = new OpenMeteoWeatherProvider(locations.getList());

        //WeatherDataProvider data = new WeatherDataProvider(response);
        //WeatherDataProvider data = new WeatherDataProvider();

        //need to update the OpenMeteoWeatherProvider for error to go away
        //WeatherDataProvider provider = new OpenMeteoWeatherProvider();
        //WeatherService service = new WeatherService(provider);
//
//        WeatherCLI iface = new WeatherCLI();
//        int flag = 0;
//        while (flag != -1) {
//            flag = iface.getInput();
//        }
        //should have (List <Location>) passed in the class
        //The next code is added to open meteo weather provider

        /*try (HttpClient client = HttpClient.newHttpClient()) {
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
                    double temp = parseTemperature(response.body());
                    renderBar(target.city(), temp);
                } else {
                    println("⚠️ " + target.city()
                            + " API Error: Code " + response.statusCode());
                }
            }
        } catch (Exception e) {
            println("❌ Operational Error: " + e.getMessage());
        }
         */
    }

//    static double parseTemperature(String json) {
//        Pattern pattern = Pattern.compile("\"temperature_2m\":\\s*([0-9.-]+)");
//        Matcher matcher = pattern.matcher(json);
//        if (matcher.find()) {
//            return Double.parseDouble(matcher.group(1));
//        }
//
//        // TODO: The final project must replace this silent fallback
//        // with an appropriate error-handling strategy.
//        return 72.0;
//    }
//
//    static void renderBar(String city, double temp) {
//        System.out.printf("%-15s | %5.1f°F [", city, temp);
//        int barLength = (int) Math.max(0, temp / 2);
//
//        for (int j = 0; j < barLength; j++) {
//            System.out.print("■");
//        }
//        for (int j = barLength; j < 40; j++) {
//            System.out.print(" ");
//        }
//        println("]");
//    }
}
