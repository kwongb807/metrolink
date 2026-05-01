import java.util.*;

public class Network {
    private Map<String, List<Connection>> adjacency = new HashMap<>();

    public void addConnection(String from, String to, double time, String line) {
        adjacency.putIfAbsent(from, new ArrayList<>());
        adjacency.putIfAbsent(to, new ArrayList<>());

        adjacency.get(from).add(new Connection(from, to, time, line));
        adjacency.get(to).add(new Connection(to, from, time, line)); // reverse
    }

    public boolean hasStation(String station) {
        return adjacency.containsKey(station);
    }

    public List<Connection> getConnections(String station) {
        return adjacency.getOrDefault(station, new ArrayList<>());
    }

    public Set<String> getAllStations() {
        return adjacency.keySet();
    }
}