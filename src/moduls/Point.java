package moduls;

public class Point {
    private double x;
    private double y;

    // constructor having both parameters
    public Point (double x, double y){
        this.x = x;
        this.y = y;
    }


    // distance(Point dest) - distance from current point to the dest point
    public double distance(Point p){
        double dx = p.x - x;
        double dy = p.y -y;
        return Math.sqrt(dx * dx + dy * dy);
    }


    // toString
    public String toSring(){
        return x + " " + y;
    }
}
