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
}