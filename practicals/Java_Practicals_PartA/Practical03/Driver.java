public class Driver {
    public static void main(String[] args) {
        Point[] points = {new Point(1,2), new Point(2,3), new Point(1,2),
                          new Point(4,5), new Point(2,3)};
        int distinct = 0;
        for (int i = 0; i < points.length; i++) {
            boolean found = false;
            for (int j = 0; j < i; j++)
                if (points[i].equals(points[j])) found = true;
            if (!found) distinct++;
        }
        System.out.println("Distinct: " + distinct);
    }
}
