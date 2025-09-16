package actions;

import entities.Entity;
import map.Coordinate;
import map.EntityMap;

import java.util.Random;

public abstract class Placement implements Action {
    protected Random random;
    protected int entityCount;

    public Placement(){
        this.random = new Random();
        this.entityCount = getEntityCount();
    }

    @Override
    public void act(EntityMap entityMap) {
        while(entityCount!=0){
            int randomRow = random.nextInt(EntityMap.HEIGHT);
            int randomColumn = random.nextInt(EntityMap.WIDTH);
            Coordinate randomCoordinate = new Coordinate(randomRow,randomColumn);
            if (!entityMap.getEntity(randomCoordinate).isPresent()){
                entityMap.putEntity(randomCoordinate, getEntityPlacement());
                entityCount--;
            }
        }
    }

    protected abstract Entity getEntityPlacement();
    protected abstract int getEntityCount();

}
