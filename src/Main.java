import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {
        try {
            Network network = CSVReader.loadNetwork("data/Metrolink_times_linecolour.csv");
            Scanner scanner = new Scanner(System.in);

            String start;
            String end;

            // get valid start
            do {
                System.out.print("Enter start station: ");
                start = scanner.nextLine().trim();

                if (!network.hasStation(start)) {
                    System.out.println("Invalid station. Try again.");
                }
            } while (!network.hasStation(start));

            // get valid end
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

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}