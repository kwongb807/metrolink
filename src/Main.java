import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            Network network = CSVReader.loadNetwork("data/Metrolink_times_linecolour.csv");
            Scanner scanner = new Scanner(System.in);

            String start;
            String end;

            do {
                System.out.print("Enter start station: ");
                start = scanner.nextLine().trim();

                if (!network.hasStation(start)) {
                    System.out.println("Invalid station. Try again.");
                }
            } while (!network.hasStation(start));

            do {
                System.out.print("Enter end station: ");
                end = scanner.nextLine().trim();

                if (!network.hasStation(end)) {
                    System.out.println("Invalid station. Try again.");
                }
            } while (!network.hasStation(end));

            System.out.println("\nValid input received:");
            System.out.println("Start: " + start);
            System.out.println("End: " + end);

            JourneyPlanner planner = new JourneyPlanner(network);
            List<String> route = planner.findAnyRoute(start, end);

            System.out.println("\nRoute:");

            if (route.isEmpty()) {
                System.out.println("No route found.");
            } else {
                for (String station : route) {
                    System.out.println(station);
                }
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}