package entities;

import map.EntityMap;

public class Herbivore extends Creature {

    public Herbivore(EntityMap entityMap) {
        super(entityMap);
        hp = 6;
        speed = 3;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    @Override
    protected Class<Grass> getFood(){
        return Grass.class;
    }




}
