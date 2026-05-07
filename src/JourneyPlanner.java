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

    public RouteResult findShortestTimeRoute(String start, String end) {
        return dijkstra(start, end, true);
    }

    public RouteResult findFewestChangesRoute(String start, String end) {
        return dijkstra(start, end, false);
    }

    private RouteResult dijkstra(String start, String end, boolean shortestTimeMode) {
        PriorityQueue<Node> queue = new PriorityQueue<>((a, b) -> {
            if (shortestTimeMode) {
                return Double.compare(a.time, b.time);
            }

            if (a.changes != b.changes) {
                return Integer.compare(a.changes, b.changes);
            }

            return Double.compare(a.time, b.time);
        });

        Map<State, Double> bestTime = new HashMap<>();
        Map<State, Integer> bestChanges = new HashMap<>();
        Map<State, State> parent = new HashMap<>();

        State startState = new State(start, null);

        bestTime.put(startState, 0.0);
        bestChanges.put(startState, 0);
        queue.add(new Node(startState, 0.0, 0));

        State bestEndState = null;

        while (!queue.isEmpty()) {
            Node currentNode = queue.poll();
            State currentState = currentNode.state;

            if (currentState.station.equals(end)) {
                bestEndState = currentState;
                break;
            }

            for (Connection connection : network.getConnections(currentState.station)) {
                String nextStation = connection.getTo();
                String nextLine = connection.getLine();

                int extraChange = 0;
                double extraTime = connection.getTime();

                if (currentState.line != null && !currentState.line.equals(nextLine)) {
                    extraChange = 1;
                    extraTime += 2.0;
                }

                State nextState = new State(nextStation, nextLine);

                double newTime = currentNode.time + extraTime;
                int newChanges = currentNode.changes + extraChange;

                boolean shouldUpdate = false;

                if (!bestTime.containsKey(nextState)) {
                    shouldUpdate = true;
                } else if (shortestTimeMode) {
                    shouldUpdate = newTime < bestTime.get(nextState);
                } else {
                    int oldChanges = bestChanges.get(nextState);
                    double oldTime = bestTime.get(nextState);

                    shouldUpdate = newChanges < oldChanges ||
                            (newChanges == oldChanges && newTime < oldTime);
                }

                if (shouldUpdate) {
                    bestTime.put(nextState, newTime);
                    bestChanges.put(nextState, newChanges);
                    parent.put(nextState, currentState);
                    queue.add(new Node(nextState, newTime, newChanges));
                }
            }
        }

        if (bestEndState == null) {
            return new RouteResult(new ArrayList<>(), 0.0, 0);
        }

        List<State> states = new ArrayList<>();
        State current = bestEndState;

        while (current != null) {
            states.add(current);
            current = parent.get(current);
        }

        Collections.reverse(states);

        List<RouteStep> steps = new ArrayList<>();

        for (int i = 0; i < states.size(); i++) {
            State state = states.get(i);
            String line = state.line;

            if (line == null && i + 1 < states.size()) {
                line = states.get(i + 1).line;
            }

            steps.add(new RouteStep(state.station, line));
        }

        return new RouteResult(
                steps,
                bestTime.get(bestEndState),
                bestChanges.get(bestEndState)
        );
    }

    private static class State {
        String station;
        String line;

        State(String station, String line) {
            this.station = station;
            this.line = line;
        }

        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof State)) return false;

            State other = (State) obj;
            return Objects.equals(station, other.station) &&
                    Objects.equals(line, other.line);
        }

        public int hashCode() {
            return Objects.hash(station, line);
        }
    }

    private static class Node {
        State state;
        double time;
        int changes;

        Node(State state, double time, int changes) {
            this.state = state;
            this.time = time;
            this.changes = changes;
        }
    }
}