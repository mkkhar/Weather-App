package weather.cli;


import weather.model.Location;
import weather.model.WeatherData;
import weather.service.WeatherService;

import java.util.List;
import java.util.Scanner;

public class WeatherCLI {

    private final WeatherService data;

    public WeatherCLI(WeatherService servicedata) {
        this.data = servicedata;
    }

    public int getInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("weather> ");
        String argv = scanner.nextLine();
        String[] input = argv.split(" ");
        switch (input[0]) {
            case "help":
                help();
                break;
            case "locations":
                locations();
                break;
            case "current":
                current(input);
                break;
            case "compare":
                compare(input);
                break;
            case "summary":
                summary(input);
                break;
            case "strongest":
                strongest();
                break;
            case "quit":
                quit();
                return -1;
            default:
                wrongCommand();
        }
        return 0;
    }

    public void help() {
        String message = "help — Display the available commands and their syntax.\n" +
                "locations — Display the locations currently known by the application.\n" +
                "strongest — Display the location with the strongest wind out of currently known locations.\n" +
                "current <location> — Display the location, current temperature,feels like temperature and humidity.\n" +
                "compare <location1> <location2> — Compare current weather for two locations.\n" +
                "summary <location> — Produce a readable sentence or short paragraph summarizing current conditions.\n" +
                "quit — Exit the application cleanly.";
        System.out.println(message);
    }


    public void locations() {
        List<Location> allLoc = this.data.getAllLocations();
        for (Location name : allLoc) {
            System.out.printf("%s (%s, %s)%n", name.city(), name.lat(), name.lon());
        }
    }

    public void strongest() {
        try {
            String name = this.data.strongestWind().location().city();
            System.out.printf("Today the strongest wind is at %s.%n", name);
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public void current(String[] input) {
        try {
            String city = "";
            if (input.length > 2) {
                city = input[1] + " " + input[2];
            } else if (input.length == 2){
                city = input[1];
            } else {
                throw new IllegalArgumentException("Error: Input incorrect location");
            }
            WeatherData currData = this.data.getCurrent(city);
            System.out.printf("%s%nCurrent temperature: %s%nFeels like: %s%nHumidity Percent: %s%n", currData.location().city(), currData.tempF(), currData.apparentTempF(), currData.humidityPercent());

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public void compare(String[] input) {
        try {
            //parsing through input to get names of both cities
            WeatherData data1;
            WeatherData data2;
            if (input.length == 3) {
                data1 = this.data.getCurrent(input[1]);
                data2 = this.data.getCurrent(input[2]);
            } else if (input.length == 4) {
                if (this.data.findLocation(input[1] + " " + input[2]) != null) {
                    data1 = this.data.getCurrent(input[1] + " " + input[2]);
                    data2 = this.data.getCurrent(input[3]);
                } else {
                    data1 = this.data.getCurrent(input[1]);
                    data2 = this.data.getCurrent(input[2] + " " + input[3]);
                }
            } else if (input.length == 5){
                data1 = this.data.getCurrent(input[1] + " " + input[2]);
                data2 = this.data.getCurrent(input[3] + " " + input[4]);
            } else {
                throw new IllegalArgumentException("Error: Input incorrect locations, check white spaces and spelling");
            }

            System.out.println(this.data.compare(data1.location().city(), data2.location().city()));
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public void summary(String[] input) {
        try {
            String city = "";
            if (input.length > 2) {
                city = input[1] + " " + input[2];
            } else if (input.length == 2) {
                city = input[1];
            } else {
                throw new IllegalArgumentException("Error: Input incorrect location");
            }
            System.out.println(this.data.summarize(city));
        } catch (Exception e) {
            System.out.println(e);
        }

    }


    public void quit() {
        System.out.println("Exiting program...");
    }

    public void wrongCommand() {
        System.out.println("Unknown command. Type 'help' to view the list of supported commands.");
    }
}
