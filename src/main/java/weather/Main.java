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

public class Main {

    public static void main(String[] args) {
        println("🌤️ Initializing Real-Time Multi-City Weather Service...");
        WeatherDataProvider provider = new OpenMeteoWeatherProvider();
        WeatherService service = new WeatherService(provider);
        WeatherCLI iface = new WeatherCLI(service);
        int flag = 0;
        while (flag != -1) {
            flag = iface.getInput();
        }
    }
}
