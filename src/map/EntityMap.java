package map;

import entities.Entity;

import java.util.*;

public class EntityMap {
    public static final int WIDTH = 14;
    public static final int HEIGHT = 14;
    public static final int NUMBER_CELLS = WIDTH * HEIGHT;
    private CoordinateComparator coordinateComparator;
    protected Map<Coordinate, Entity> map ;

    public EntityMap(){
        this.coordinateComparator = new CoordinateComparator();
        this.map = new TreeMap<>(coordinateComparator.getCoordinateComparator());

        for (int i=0; i<WIDTH; i++){
            for (int j=0; j<HEIGHT; j++){
                map.put(new Coordinate(i, j), null);
            }
        }
    }




    public Set<Coordinate> getCoordinates(){
        return Collections.unmodifiableSet(map.keySet());
    }

    public Optional<Entity> getEntity(Coordinate coordinate){
        return Optional.ofNullable(map.get(coordinate));
    }

    public void putEntity(Coordinate coordinate, Entity entity){
        map.put(coordinate, entity);
    }

}

