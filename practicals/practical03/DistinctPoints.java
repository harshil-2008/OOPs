import java.util.Objects;

class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

public class DistinctPoints {
    public static void main(String[] args) {
        Point[] points = {
            new Point(1, 2),
            new Point(3, 4),
            new Point(1, 2), // duplicate
            new Point(5, 6),
            new Point(3, 4)  // duplicate
        };

        System.out.println("Total points: " + points.length);
        int distinctCount = 0;

        for (int i = 0; i < points.length; i++) {
            boolean alreadyAppeared = false;
            for (int j = 0; j < i; j++) {
                if (points[i].equals(points[j])) {
                    alreadyAppeared = true;
                    break;
                }
            }
            if (!alreadyAppeared) {
                distinctCount++;
            }
        }

        System.out.println("Distinct: " + distinctCount);
    }
}
