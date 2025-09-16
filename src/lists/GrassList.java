package lists;

import entities.Grass;
import map.EntityMap;

public class GrassList extends EntityList<Grass> {
    public GrassList(EntityMap entityMap) {
        super(entityMap);
    }

    @Override
    protected Class<Grass> getEntityType(){
        return Grass.class;
    }


}
