package actions;

import entities.Herbivore;
import lists.HerbivoreList;
import map.EntityMap;


public class MoveHerbivore extends Move {
    @Override
    public void act(EntityMap entityMap) {
        HerbivoreList herbivoreList = new HerbivoreList(entityMap);
        for (Herbivore herbivore:herbivoreList.getList()){
            herbivore.makeMove();
        }
    }
}
