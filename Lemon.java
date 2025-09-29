package fruitninja;
import cs15.prj.fruitNinjaSupport.CS15Blade;
import cs15.prj.fruitNinjaSupport.CS15ScoreController;
import cs15.prj.fruitNinjaSupport.Constants;

/**
 * This is the Lemon class which inherits from Fruit
 * and implements Playable interface.
 */
public class Lemon extends Fruit {

    /**
     * The constructor of Lemon.
     *
     * Defines its scoreController parameter and inherits its superclass constructor.
     */
    public Lemon(CS15ScoreController scoreController) {
        super(scoreController);
    }

    /**
     * This method gets Lemon image.
     */
    public String getImage() {
        return Constants.LEMON_PATH;
    }

    /**
     * This method moves Lemon.
     */
    @Override
    public void move() {
        super.move();
    }

    /**
     * This method makes Lemon to splash and chop graphically
     * when it chops the blade.
     *
     * Changes the current blade to a glitter one.
     */
    @Override
    public void chopped(CS15Blade ownBlade) {
        super.chopped(ownBlade);
        ownBlade.changeGlitterBlade();
    }

    /**
     * This method updates the score controller.
     */
    @Override
    public void updateScore(CS15ScoreController scoreController) {
        scoreController.addToScore(10);
    }
}
