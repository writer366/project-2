package render;

public enum Sprite {
    EMPTINESS("⚫\uFE0F"), ROCK("\uD83E\uDEA8"), TREE("\uD83C\uDF32"), GRASS("\uD83C\uDF31"), HERBIVORE("\uD83D\uDC0F"), PREDATOR("\uD83D\uDC3A");

    private String drawing;
    Sprite(String drawing) {
        this.drawing = drawing;
    }

    public String getDrawing() {
        return drawing;
    }



}
