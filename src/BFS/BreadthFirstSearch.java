package BFS;

import entities.*;
import map.*;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import lists.*;

public class BreadthFirstSearch {
    private Coordinate coordinateStartNode;
    private EntityMap entityMap;
    private EntityList entityList;
    private List<Entity> foodList;
    private Queue<Node> queue;
    private Map<Coordinate, Boolean> visited;
    private final static int SAME_AXIS = 0;
    private final static int ADJACENT_AXIS = 1;

    public BreadthFirstSearch(Coordinate coordinateStartNode, EntityMap entityMap) {
        this.coordinateStartNode = coordinateStartNode;
        this.entityMap = entityMap;

        if (entityMap.getEntity(coordinateStartNode).isPresent() && entityMap.getEntity(coordinateStartNode).get() instanceof Herbivore){
            this.entityList = new GrassList(entityMap);
            this.foodList = entityList.getList();
        }else if(entityMap.getEntity(coordinateStartNode).isPresent() && entityMap.getEntity(coordinateStartNode).get() instanceof Predator){
            this.entityList = new HerbivoreList(entityMap);
            this.foodList = entityList.getList();
        }
        this.queue = new ArrayBlockingQueue(EntityMap.NUMBER_CELLS);
        this.visited = new HashMap<>(EntityMap.NUMBER_CELLS);

        for (int i = 0; i < EntityMap.WIDTH; i++) {
            for (int j = 0; j < EntityMap.HEIGHT; j++) {
                this.visited.put(new Coordinate(i,j),false);
            }
        }
    }

    public Node getTargetNode(){
        Node startNode = new Node(coordinateStartNode, null);
        queue.add(startNode);
        while (!queue.isEmpty()){
            Node firstNode =  queue.poll();
            Coordinate coordinateFirst = firstNode.getCoordinateNode();
            Optional<Entity> entityFirst = entityMap.getEntity(coordinateFirst);

            if (entityFirst.isPresent() && foodList.contains(entityFirst.get())) {
                return firstNode;
            }

            visited.put(coordinateFirst, true);

            Optional<Entity> optionalStartEntity = entityMap.getEntity(coordinateStartNode);
            Entity startEntity = optionalStartEntity.orElse(null);

            Map<Coordinate, Entity> heirs = new HashMap<>();
            for (Coordinate coordinate: entityMap.getCoordinates()){
                int difRow = Math.abs((coordinate.getRow() - coordinateFirst.getRow()));
                int difColumn = Math.abs((coordinate.getColumn() - coordinateFirst.getColumn()));
                Optional<Entity> optionalCurrentEntity = entityMap.getEntity(coordinate);
                Entity currentEntity = optionalCurrentEntity.orElse(null);

                boolean isHerbivore = startEntity instanceof Herbivore && ((currentEntity == null) || (currentEntity instanceof Grass));
                boolean isPredator = startEntity instanceof Predator && ((currentEntity == null) || (currentEntity instanceof Herbivore));

                if (((difRow == ADJACENT_AXIS && difColumn==SAME_AXIS) || (difColumn == ADJACENT_AXIS && difRow ==SAME_AXIS)) && (isHerbivore || isPredator)){
                    heirs.put(coordinate, currentEntity);
                }
            }

            for (Map.Entry<Coordinate, Entity> heir: heirs.entrySet()){
                Coordinate heirCoordinate = heir.getKey();
                if (!visited.get(heirCoordinate)){
                    queue.add(new Node(heirCoordinate, firstNode));
                    visited.put(heirCoordinate, true);
                }
            }
        }
        return startNode;
    }

    public Stack<Coordinate> getWay(){
        Node currentNode = getTargetNode();
        Stack<Coordinate> way = new Stack<>();
        while(currentNode.getParentNode()!=null){
            Coordinate coordinateCurrentNode = currentNode.getCoordinateNode();
            way.add(coordinateCurrentNode);
            currentNode = currentNode.getParentNode();
        }
        return way;
    }

    public Coordinate comeFrom(){
        return this.coordinateStartNode;
    }

    public Coordinate comeWhere(){
        Stack <Coordinate> way = this.getWay();
        if (!way.isEmpty())
            return way.pop();
        else
            return comeFrom();
    }


}
