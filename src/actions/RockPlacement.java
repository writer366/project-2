package actions;

import entities.Entity;
import entities.Rock;
import map.EntityMap;

public class RockPlacement extends Placement {
    private static final int rockCount = EntityMap.NUMBER_CELLS / 10;


    @Override
    protected Entity getEntityPlacement() {
        return new Rock();
    }

    @Override
    protected int getEntityCount() {
        return rockCount;
    }


}
