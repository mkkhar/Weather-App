package weather.cli;


public class WeatherCLI {
    public String help() {
        String message = "help — Display the available commands and their syntax.\n" +
                "locations — Display the locations currently known by the application. At minimum, support Chicago, Los\n" +
                "Angeles, and New York.\n" +
                "current <location> — Display the location, current temperature, and at least two additional current-weather\n" +
                "measurements selected from the API.\n" +
                "compare <location1> <location2> — Compare current weather for two locations. At minimum, compare\n" +
                "temperature and the additional measurements your application supports.\n" +
                "summary <location> — Produce a readable sentence or short paragraph summarizing current conditions.\n" +
                "quit — Exit the application cleanly.";
        return message;
    }


    public String locations() {


    }


    public String current (String location) {


    }


    public String compare (String location1, String location2) {


    }


    public String summary (String location) {


    }


    public String quit() {


    }
