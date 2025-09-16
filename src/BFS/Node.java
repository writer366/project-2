package BFS;

import map.Coordinate;

public class Node {

    private Node parentNode;
    private Coordinate coordinateNode;

    public Node(Coordinate coordinateNode, Node parentNode) {
        this.coordinateNode = coordinateNode;
        this.parentNode = parentNode;
    }

    public Coordinate getCoordinateNode() {
        return coordinateNode;
    }

    public Node getParentNode() {
        return parentNode;
    }
}
