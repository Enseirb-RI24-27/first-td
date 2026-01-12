public class Point2D {
    String name;
    int x;
    int y;

    Point2D() {
        this(0, 0);
    }

    Point2D(int x, int y) {
        this("Sans nom", x, y);
    }

    Point2D(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    Point2D(Point2D other) {
        this(other.name, other.x, other.y);
    }
}
