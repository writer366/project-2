package actions;

import entities.Entity;
import entities.Tree;
import map.EntityMap;

public class TreePlacement extends Placement {
    private static final int treeCount = EntityMap.NUMBER_CELLS / 10;

    @Override
    protected Entity getEntityPlacement() {
        return new Tree();
    }

    @Override
    protected int getEntityCount() {
        return treeCount;
    }
}
