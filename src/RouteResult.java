import java.util.*;

public class RouteResult {
    private List<RouteStep> steps;
    private double totalTime;

    public RouteResult(List<RouteStep> steps, double totalTime) {
        this.steps = steps;
        this.totalTime = totalTime;
    }

    public List<RouteStep> getSteps() {
        return steps;
    }

    public double getTotalTime() {
        return totalTime;
    }
}