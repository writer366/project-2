package entities;

import BFS.BreadthFirstSearch;
import map.Coordinate;
import map.EntityMap;

import java.util.Optional;

public  abstract class Creature extends Entity {
    protected int speed;
    protected int hp;

    protected EntityMap entityMap;

    public Creature(EntityMap entityMap) {
        this.entityMap = entityMap;
    }

    public Coordinate getCoordinate(){
        try {
            for (Coordinate coordinate: entityMap.getCoordinates()){
                if (entityMap.getEntity(coordinate).isPresent() && entityMap.getEntity(coordinate).get().equals(this)){
                    return coordinate;
                }
            }
            throw new IllegalStateException();
        }catch(IllegalStateException e){
            System.out.println("Creature not found on the map");
            return new Coordinate(Coordinate.COORDINATE_NOT_FOUND,Coordinate.COORDINATE_NOT_FOUND);
        }
    }

    public void makeMove(){
        boolean isGo = false;
        for (int i=0; i<speed; i++){
            BreadthFirstSearch breadthFirstSearch = new BreadthFirstSearch(getCoordinate(),entityMap);
            Coordinate moveCoordinate = breadthFirstSearch.comeWhere();
            Coordinate currentCoordinate = breadthFirstSearch.comeFrom();
            if (isNextEat(moveCoordinate, this.getFood())){
                if (isGo)
                    break;
                eat(currentCoordinate, moveCoordinate);
                break;
            }else{
                go(currentCoordinate, moveCoordinate);
                isGo = true;
            }
        }

    }

    protected void eat(Coordinate currentCoordinate, Coordinate moveCoordinate){
        go(currentCoordinate, moveCoordinate);
    }

    protected void go(Coordinate currentCoordinate, Coordinate moveCoordinate){
        entityMap.putEntity(currentCoordinate, null);
        entityMap.putEntity(moveCoordinate, this);
    }

    protected boolean isNextEat(Coordinate moveCoordinate, Class<? extends Entity> type){
        Optional<Entity> optionalEntity = entityMap.getEntity(moveCoordinate);
        return optionalEntity.isPresent() && type.isInstance(optionalEntity.get());
    }

    protected abstract Class<? extends Entity> getFood();
}

