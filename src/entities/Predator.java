package entities;

import map.Coordinate;
import map.EntityMap;

public class Predator extends Creature {
    public static final int ATTACK_POWER = 2;

    public Predator(EntityMap entityMap) {
        super(entityMap);
        speed = 2;
        hp = 6;
    }

    protected Class<Herbivore> getFood(){
        return Herbivore.class;
    }

    @Override
    protected void eat(Coordinate currentCoordinate, Coordinate moveCoordinate){
        Herbivore herbivore = (Herbivore) entityMap.getEntity(moveCoordinate).get();
        if ((herbivore.getHp() - ATTACK_POWER) >0){
            attack(herbivore);
        }else{
            go(currentCoordinate, moveCoordinate);
        }
    }

    protected void attack(Herbivore herbivore){
        herbivore.setHp(herbivore.getHp() - ATTACK_POWER);
    }


}
