import java.util.*;

public class JourneyPlanner {
    private Network network;

    public JourneyPlanner(Network network) {
        this.network = network;
    }

    public List<String> findAnyRoute(String start, String end) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();

        queue.add(start);
        visited.add(start);
        parent.put(start, null);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(end)) {
                break;
            }

            for (Connection connection : network.getConnections(current)) {
                String next = connection.getTo();

                if (!visited.contains(next)) {
                    visited.add(next);
                    parent.put(next, current);
                    queue.add(next);
                }
            }
        }

        if (!visited.contains(end)) {
            return new ArrayList<>();
        }

        List<String> route = new ArrayList<>();
        String current = end;

        while (current != null) {
            route.add(current);
            current = parent.get(current);
        }

        Collections.reverse(route);
        return route;
    }

    public RouteResult findShortestRoute(String start, String end) {
        Map<String, Double> distance = new HashMap<>();
        Map<String, String> parentStation = new HashMap<>();
        Map<String, String> parentLine = new HashMap<>();
        Map<String, String> currentLineAtStation = new HashMap<>();

        PriorityQueue<String> queue = new PriorityQueue<>(
            Comparator.comparingDouble(station -> distance.getOrDefault(station, Double.MAX_VALUE))
        );

        distance.put(start, 0.0);
        parentStation.put(start, null);
        currentLineAtStation.put(start, null);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(end)) {
                break;
            }

            String currentLine = currentLineAtStation.get(current);

            for (Connection connection : network.getConnections(current)) {
                String next = connection.getTo();
                String nextLine = connection.getLine();

                double extraTime = connection.getTime();

                if (currentLine != null && !currentLine.equals(nextLine)) {
                    extraTime += 2.0;
                }

                double newDistance = distance.get(current) + extraTime;

                if (newDistance < distance.getOrDefault(next, Double.MAX_VALUE)) {
                    distance.put(next, newDistance);
                    parentStation.put(next, current);
                    parentLine.put(next, nextLine);
                    currentLineAtStation.put(next, nextLine);
                    queue.add(next);
                }
            }
        }

        if (!distance.containsKey(end)) {
            return new RouteResult(new ArrayList<>(), 0);
        }

        List<RouteStep> steps = new ArrayList<>();
        String current = end;

        while (current != null) {
            String line = parentLine.get(current);
            steps.add(new RouteStep(current, line));
            current = parentStation.get(current);
        }

        Collections.reverse(steps);

        return new RouteResult(steps, distance.get(end));
    }
}