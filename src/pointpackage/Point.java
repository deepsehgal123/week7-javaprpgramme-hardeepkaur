package pointpackage;

public class Point {


    private int x;
    private int y;

    // No-arg constructor
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // Constructor with parameters
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // getX
    public int getX() {
        return this.x;
    }

    // getY
    public int getY() {
        return this.y;
    }

    // setX
    public void setX(int x) {
        this.x = x;
    }

    // setY
    public void setY(int y) {
        this.y = y;
    }

    // distance to an (x,y)
    public double distance(int x, int y) {
        int dx = this.x - x;
        int dy = this.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // distance to origin
    public double distance() {
        return distance(0, 0);
    }

    // distance to another point
    public double distance(Point another) {
        return distance(another.getX(), another.getY());
    }
}