public class RouteStep {
    private String station;
    private String line;

    public RouteStep(String station, String line) {
        this.station = station;
        this.line = line;
    }

    public String getStation() {
        return station;
    }

    public String getLine() {
        return line;
    }
}