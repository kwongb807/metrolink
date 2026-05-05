import java.util.*;

public class RouteResult {
    private List<RouteStep> steps;
    private double totalTime;
    private int totalChanges;

    public RouteResult(List<RouteStep> steps, double totalTime) {
        this.steps = steps;
        this.totalTime = totalTime;
        this.totalChanges = totalChanges;
    }

    public List<RouteStep> getSteps() {
        return steps;
    }

    public double getTotalTime() {
        return totalTime;
    }

    public int getTotalChanges() {
        return totalChanges;    
    }
}