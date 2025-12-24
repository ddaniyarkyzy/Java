package moduls;

import java.util.ArrayList;

public class Shape {
    // Container of Points
    private ArrayList<Point> points = new ArrayList<>();

    // Adds a point to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // Calculates the perimeter of the shape
    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size()); // Ensure the last point connects to the first
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    // Returns the longest side of the shape
    public double getLongest() {
        double max = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            double distance = current.distance(next);
            if (distance > max) {
                max = distance;
            }
        }
        return max;
    }

    // Returns the average side length of the shape
    public double getAverageSide() {
        if (points.size() < 2) {
            return 0; // No sides if less than 2 points
        }

        double totalLength = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            totalLength += current.distance(next);
        }
        return totalLength / points.size();
    }
}
