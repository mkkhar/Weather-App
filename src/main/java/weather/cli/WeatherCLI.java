package weather.cli;


public class WeatherCLI {

    public WeatherCLI(String[] input) {
        switch (input[0]) {
            case "help": help();
            case "locations": locations();
            case "current": current(input[1]);
            case "compare": compare(input[1], input[2]);
            case "summary": summary(input[1]);
            case "quit": quit();
            default: wrongCommand();
        }
    }


}
    public void help() {
        String message = "help — Display the available commands and their syntax.\n" +
                "locations — Display the locations currently known by the application. At minimum, support Chicago, Los\n" +
                "Angeles, and New York.\n" +
                "current <location> — Display the location, current temperature, and at least two additional current-weather\n" +
                "measurements selected from the API.\n" +
                "compare <location1> <location2> — Compare current weather for two locations. At minimum, compare\n" +
                "temperature and the additional measurements your application supports.\n" +
                "summary <location> — Produce a readable sentence or short paragraph summarizing current conditions.\n" +
                "quit — Exit the application cleanly.";
        System.out.println(message);
    }


    public void locations() {


    }


    public void current (String location) {


    }


    public void compare (String location1, String location2) {


    }


    public void summary (String location) {


    }


    public void quit() {


    }

    public void wrongCommand() {

    }
