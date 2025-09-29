package fruitninja;
import cs15.prj.fruitNinjaSupport.CS15Blade;
import cs15.prj.fruitNinjaSupport.CS15Fruit;
import cs15.prj.fruitNinjaSupport.CS15ScoreController;

/**
 * This is the Fruit class which inherits from CS15Fruit
 * and implements Playable interface.
 */
public class Fruit extends CS15Fruit implements Playable {
    private CS15ScoreController scoreController;

    /**
     * The constructor of Fruit. Defines its scoreController parameter
     * each subclass is going to have and communicate with.
     *
     * Fruit inherits its superclass constructor, assign the passed
     * scoreController, and add methods.
     */
    public Fruit(CS15ScoreController scoreController) {
        super();
        this.scoreController = scoreController;
        this.wash();
        this.ripen();
    }

    /**
     * This method moves any fruit.
     */
    @Override
    public void move() {
        this.moveFruit();
    }

    /**
     * This method makes any fruit to splash and chop graphically
     * when it chops the blade.
     */
    @Override
    public void chopped(CS15Blade blade) {
        this.splash();
        this.chopGraphically();
    }

    /**
     * This method updates the score controller.
     */
    @Override
    public void updateScore(CS15ScoreController scoreController) {
        scoreController.addToScore(0);
    }
}
