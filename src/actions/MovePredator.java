package actions;

import entities.Predator;
import lists.PredatorList;
import map.EntityMap;

public class MovePredator extends Move {
    @Override
    public void act(EntityMap entityMap) {
        PredatorList predatorList = new PredatorList(entityMap);
        for (Predator predator: predatorList.getList()){
            predator.makeMove();
        }
    }
}
