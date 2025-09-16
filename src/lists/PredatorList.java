package lists;

import entities.Predator;
import map.EntityMap;

public class PredatorList extends EntityList<Predator> {
    public PredatorList(EntityMap entityMap) {
        super(entityMap);
    }

    @Override
    protected Class<Predator> getEntityType(){
        return Predator.class;
    }
}
