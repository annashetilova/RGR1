package rgr;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class TabularFunction implements Evaluatable {
    private TreeSet<Point2D> points;

    public TabularFunction() {
        this.points = new TreeSet<>();
    }

    public void loadFromCsv(String filePath) throws IOException {
        points.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split("[,;]");
                if (values.length >= 2) {
                    try {
                        double x = Double.parseDouble(values[0].trim());
                        double y = Double.parseDouble(values[1].trim());
                        points.add(new Point2D(x, y));
                    } catch (NumberFormatException ignored) {}
                }
            }
        }
    }

    @Override
    public double evalf(double x) {
        // Інтерполяція поліномом Лагранжа
        List<Point2D> data = new ArrayList<>(points);
        double result = 0.0;
        int n = data.size();

        for (int k = 0; k < n; k++) {
            double numer = 1.0;
            double denom = 1.0;
            for (int j = 0; j < n; j++) {
                if (j != k) {
                    numer *= (x - data.get(j).getX());
                    denom *= (data.get(k).getX() - data.get(j).getX());
                }
            }
            result += data.get(k).getY() * numer / denom;
        }
        return result;
    }
}