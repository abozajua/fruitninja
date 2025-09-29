package fruitninja;
import cs15.prj.fruitNinjaSupport.CS15Blade;
import cs15.prj.fruitNinjaSupport.CS15ScoreController;
import cs15.prj.fruitNinjaSupport.Constants;

/**
 * This is the Apple class which inherits from Fruit
 * and implements Playable interface.
 */
public class Apple extends Fruit {

    /**
     * The constructor of Apple.
     *
     * Defines its scoreController parameter and inherits its superclass constructor.
     */
    public Apple(CS15ScoreController scoreController) {
        super(scoreController);
    }

    /**
     * This method gets Apple image.
     */
    public String getImage() {
        return Constants.APPLE_PATH;
    }

    /**
     * This method moves Apple.
     */
    @Override
    public void move() {
        super.move();
    }

    /**
     * This method makes Apple to splash and chop graphically
     * when it chops the blade.
     *
     * Changes the current blade to a mirrored one.
     */
    @Override
    public void chopped(CS15Blade ownBlade) {
        super.chopped(ownBlade);
        ownBlade.changeMirroredBlade();
    }

    /**
     * This method updates the score controller.
     */
    @Override
    public void updateScore(CS15ScoreController scoreController) {
        scoreController.addToScore(5);
    }
}
