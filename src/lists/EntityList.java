package lists;

import entities.Entity;
import map.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


public abstract class EntityList<E extends Entity> {
    protected EntityMap entityMap;
    protected List<E> list;

    public EntityList(EntityMap entityMap){
        this.entityMap = entityMap;
        list = new ArrayList<>();
    }

    protected abstract Class<E> getEntityType();


    private  void add() {
        for (Coordinate coordinate: entityMap.getCoordinates()){
            Optional<Entity> optionalEntity = entityMap.getEntity(coordinate);
            Entity entity = optionalEntity.orElse(null);
            if (getEntityType().isInstance(entity)){
                list.add(getEntityType().cast(entity));
            }
        }
    }

    public List<E> getList(){
        this.add();
        return Collections.unmodifiableList(list);
    }

}
