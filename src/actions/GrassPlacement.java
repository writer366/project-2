package actions;

import entities.Entity;
import entities.Grass;
import map.EntityMap;

public class GrassPlacement extends Placement {
    private static final int grassCount = EntityMap.NUMBER_CELLS / 15;

    @Override
    protected Entity getEntityPlacement() {
        return new Grass();
    }

    @Override
    protected int getEntityCount() {
        return grassCount;
    }
}
