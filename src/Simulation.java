import actions.*;
import map.EntityMap;
import render.Renderer;
import java.util.*;

public class Simulation {
    public static final int PAUSE_TIME = 2000;
    private final static String STEP = "1";
    private final static String ENDLESS_CYCLE = "2";
    private final static String EXIT = "3";
    private final static String PAUSE = "4";
    private boolean isStart;
    private boolean isPause;
    private boolean isEnd;
    private List<Action> initActions;
    private List<Action> turnActions;
    private EntityMap entityMap;
    private Renderer renderer;


    public Simulation(){
        this.isStart = false;
        this.isPause = false;
        this.isEnd = false;
        this.initActions = new ArrayList<>();
        this.turnActions = new ArrayList<>();
        this.entityMap = new EntityMap();
        this.renderer = new Renderer(entityMap);

        this.initActions.add(new RockPlacement());
        this.initActions.add(new TreePlacement());
        this.initActions.add(new GrassPlacement());
        this.initActions.add(new HerbivorePlacement(entityMap));
        this.initActions.add(new PredatorPlacement(entityMap));

        this.turnActions.add(new MoveHerbivore());
        this.turnActions.add(new MovePredator());
    }


    public void nextTurn(){
        if (!isStart){
            for (Action action: initActions){
                action.act(entityMap);
            }
            renderer.printEntityMap();
            isStart=true;
        }else{
            for (Action action: turnActions){
                action.act(entityMap);
            }
            renderer.printEntityMap();
        }
    }


    public void startSimulation(){
        isPause = false;
        while (!isPause){
            nextTurn();
            pause();
        }

    }
    public void pauseSimulation(){
        isPause = true;
    }

    public void start() {
        renderer.printMenu();
        while (!isEnd){
            String choiceSimulation = checkInput();
            processInput(choiceSimulation);
        }
    }

    public void pause(){
        try {
            Thread.sleep(PAUSE_TIME);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private String checkInput(){
        String choiceSimulation;
        while (true){
            choiceSimulation = enter();
            if (choiceSimulation.equals(STEP) || choiceSimulation.equals(ENDLESS_CYCLE) || choiceSimulation.equals(EXIT) ){
                break;
            }else{
                System.out.println("Ввод некорректен. Введите другой вариант");
            }
        }
        return choiceSimulation;
    }

    public String enter(){
        Scanner scanner = new Scanner(System.in);
        return scanner.next();
    }


    private void processInput(String choiceSimulation){
        switch (choiceSimulation){
            case STEP:
                this.nextTurn();
                pause();
                break;
            case ENDLESS_CYCLE:
                pause();
                checkPauseSimulation();
                this.startSimulation();
                break;
            case EXIT:
                makeEnd();
                break;
        }
    }

    private void checkPauseSimulation(){
        Thread inputThread = new Thread(() -> {
            while (true){
                String inputPause = enter();
                if (inputPause.equals(PAUSE)){
                    this.pauseSimulation();
                    break;
                }
            }
        });
        inputThread.setDaemon(true);
        inputThread.start();
    }

    public void makeEnd(){
        isEnd = true;
    }

}
