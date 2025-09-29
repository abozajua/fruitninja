package fruitninja;
import cs15.prj.fruitNinjaSupport.CS15Blade;
import cs15.prj.fruitNinjaSupport.CS15FruitNinjaGame;
import cs15.prj.fruitNinjaSupport.CS15ScoreController;

/**
 * This is the Game class which inherits from CS15FruitNinjaGame.
 *
 * The top-level class that declare the blade and scoreController instances.
 */
public class Game extends CS15FruitNinjaGame {
    private CS15Blade blade;
    private CS15ScoreController scoreController;

    /**
     * The constructor of the Game defines its scoreController parameter.
     * The blade and scoreController are initialized here.
     *
     * It also adds the blade and start the game.
     */
    public Game(CS15ScoreController scoreController) {
        super();
        this.blade = new CS15Blade("my blade");
        this.scoreController = scoreController;
        super.addBlade(this.blade);
        super.startGame();
    }

    /**
     * This method is called automatically every few milliseconds
     * to ensure fruits' continuous movement and reactions.
     *
     * Updates the score and the blade when it chops a fruit.
     */
    public void updateChoppable(Playable object) {
        object.move();
        if (this.blade.checkIntersection(object) == true) {
            object.chopped(this.blade);
            object.updateScore(this.scoreController);
        }
    }

    /**
     * This method generates a new fruit or bomb offscreen randomly.
     */
    @Override
    public Object launchItem() {
        int fruitDisplay = (int) (Math.random() * 5);
        switch (fruitDisplay) {
            case 0:
                return new Apple(scoreController);
            case 1:
                return new Lemon(scoreController);
            case 2:
                return new Peach(scoreController);
            case 3:
                return new Pear(scoreController);
            case 4:
                return new Bomb();
            default:
                return null;
        }
    }

    /* Do not modify anything below this line! */
    @Override
    public void updateChoppableHelper() {
        this.updateChoppable(this.getCurrentItem());
    }
}
