package lists;
import map.*;
import entities.Herbivore;

public class HerbivoreList extends EntityList<Herbivore> {
    public HerbivoreList(EntityMap entityMap) {
        super(entityMap);
    }

    @Override
    protected Class<Herbivore> getEntityType(){
        return Herbivore.class;
    }

}
