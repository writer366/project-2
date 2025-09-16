package map;

import java.util.Comparator;

public class CoordinateComparator{
    private final Comparator<Coordinate> coordinateComparator = new Comparator<Coordinate>() {
        @Override
        public int compare(Coordinate o1, Coordinate o2) {
            return Integer.compare(o1.getColumn(), o2.getColumn());
        }
    }.thenComparing(new Comparator<Coordinate>() {
        @Override
        public int compare(Coordinate o1, Coordinate o2) {
            return Integer.compare(o1.getRow(), o2.getRow());
        }
    });

    public Comparator<Coordinate> getCoordinateComparator() {
        return coordinateComparator;
    }
}
