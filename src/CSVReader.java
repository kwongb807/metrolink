import java.io.*;

public class CSVReader {

    public static Network loadNetwork(String filename) throws IOException {
        Network network = new Network();

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        String currentLine = "";
        boolean firstLine = true;

        while ((line = br.readLine()) != null) {
            line = line.trim();

            if (line.isEmpty()) continue;

            // skip header
            if (firstLine) {
                firstLine = false;
                continue;
            }

            String[] parts = line.split(",");

            // line name (e.g. yellow)
            if (parts.length < 3) {
                currentLine = line.toLowerCase();
            } else {
                String from = parts[0];
                String to = parts[1];
                double time = Double.parseDouble(parts[2]);

                network.addConnection(from, to, time, currentLine);
            }
        }

        br.close();
        return network;
    }
}
