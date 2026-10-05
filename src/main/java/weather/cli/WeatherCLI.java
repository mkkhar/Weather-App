//package weather.cli;
//
//
//import weather.model.Location;
//import weather.model.WeatherData;
//
//import java.util.List;
//import java.util.Scanner;
//
//public class WeatherCLI {
//
//    private WeatherData locData;
//
//    public WeatherCLI () {}
//    public WeatherCLI(WeatherData locats) {
//        this.locData = locats;
//    }
//
//    public int getInput() {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("weather> ");
//        String argv = scanner.nextLine();
//        String[] input = argv.split(" ");
//        switch (input[0]) {
//            case "help":
//                help();
//                break;
//            case "locations":
//                locations(this.locData);
//                break;
//            case "current":
//                current(input[1]);
//                break;
//            case "compare":
//                compare(input[1], input[2]);
//                break;
//            case "summary":
//                summary(input[1]);
//                break;
//            case "quit":
//                quit();
//                return -1;
//            default:
//                wrongCommand();
//        }
//        return 0;
//    }
//
//    public void help() {
//        String message = "help — Display the available commands and their syntax.\n" +
//                "locations — Display the locations currently known by the application. At minimum, support Chicago, Los\n" +
//                "Angeles, and New York.\n" +
//                "current <location> — Display the location, current temperature, and at least two additional current-weather\n" +
//                "measurements selected from the API.\n" +
//                "compare <location1> <location2> — Compare current weather for two locations. At minimum, compare\n" +
//                "temperature and the additional measurements your application supports.\n" +
//                "summary <location> — Produce a readable sentence or short paragraph summarizing current conditions.\n" +
//                "quit — Exit the application cleanly.";
//        System.out.println(message);
//    }
//
//
//    public void locations(WeatherData locats) {
//        List<Location> allLoc = locats.getList();
//        for (Location name : allLoc) {
//            System.out.println(name.city());
//        }
//
//
//    }
//
//
//    public void current(String location) {
//
//
//    }
//
//
//    public void compare(String location1, String location2) {
//
//
//    }
//
//
//    public void summary(String location) {
//
//
//    }
//
//
//    public void quit() {
//
//
//    }
//
//    public void wrongCommand() {
//
//    }
//}
