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

            RouteResult result = planner.findShortestRoute(start, end);
            List<RouteStep> route = result.getSteps();

            System.out.println("\nShortest-time route:");

            if (route.isEmpty()) {
                System.out.println("No route found.");
            } else {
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
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}