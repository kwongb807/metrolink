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

            System.out.println("\nChoose route option:");
            System.out.println("1. Shortest time");
            System.out.println("2. Fewest changes");
            System.out.print("Enter option: ");

            int option = Integer.parseInt(scanner.nextLine());

            JourneyPlanner planner = new JourneyPlanner(network);
            RouteResult result;

            if (option == 2) {
                result = planner.findFewestChangesRoute(start, end);
                System.out.println("\n*** Route with Fewest Changes ***");
            } else {
                result = planner.findShortestTimeRoute(start, end);
                System.out.println("\n*** Shortest Time Route ***");
            }

            printRoute(result);

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printRoute(RouteResult result) {
        List<RouteStep> route = result.getSteps();

        if (route.isEmpty()) {
            System.out.println("No route found.");
            return;
        }

        String previousLine = null;

        for (RouteStep step : route) {
            String line = step.getLine();

            if (line != null && previousLine != null && !line.equals(previousLine)) {
                System.out.println("*** Change line to " + line + " line ***");
            }

            if (line == null) {
                System.out.println(step.getStation());
            } else {
                System.out.println(step.getStation() + " on " + line + " line");
            }

            if (line != null) {
                previousLine = line;
            }
        }

        System.out.println("\nOverall Journey Time (mins) = " + result.getTotalTime());
        System.out.println("Total Changes = " + result.getTotalChanges());
    }
}