package render;

import entities.*;
import map.Coordinate;
import map.EntityMap;

import java.util.Optional;

public class Renderer{
    private EntityMap entityMap;

    public Renderer(EntityMap entityMap){
        this.entityMap = entityMap;
    }


    public void printEntityMap(){
        int counterCell = 0;
        for (Coordinate coordinate : entityMap.getCoordinates()){
            counterCell++;
            Optional<Entity> currentCell = entityMap.getEntity(coordinate);
            if (currentCell.isPresent()){
                Entity entity = currentCell.get();
                switch (entity) {
                    case Rock rock:
                        System.out.print(Sprite.ROCK.getDrawing());
                        break;
                    case Tree tree:
                        System.out.print(Sprite.TREE.getDrawing());
                        break;
                    case Grass grass:
                        System.out.print(Sprite.GRASS.getDrawing());
                        break;
                    case Herbivore herbivore:
                        System.out.print(Sprite.HERBIVORE.getDrawing());
                        break;
                    case Predator predator:
                        System.out.print(Sprite.PREDATOR.getDrawing());
                        break;
                    default:
                        try{
                            throw new IllegalStateException();
                        }catch (IllegalStateException e){
                            System.out.println("Unexpected value: " + entity);
                        }
                }
            }else{
                System.out.print(Sprite.EMPTINESS.getDrawing());
            }

            if (counterCell % EntityMap.WIDTH==0)
                System.out.println();
        }
        System.out.println();

    }

    public void printMenu(){
        System.out.print(""" 
        Выберите вариант симуляции:
        1 - Просимулировать один ход 
        2 - Запустить бесконечный цикл симуляции (4 - Приостановить бесконечный цикл симуляции)
        3 - Выйти из программы
        """);
    }
}
