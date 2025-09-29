package fruitninja;
import cs15.prj.fruitNinjaSupport.CS15Blade;
import cs15.prj.fruitNinjaSupport.CS15ScoreController;
import cs15.prj.fruitNinjaSupport.Constants;

/**
 * This is the Peach class which inherits from Fruit
 * and implements Playable interface.
 */
public class Peach extends Fruit {

    /**
     * The constructor of Peach.
     *
     * Defines its scoreController parameter and inherits its superclass constructor.
     */
    public Peach(CS15ScoreController scoreController) {
        super(scoreController);
    }

    /**
     * This method gets Peach image.
     */
    public String getImage() {
        return Constants.PEACH_PATH;
    }

    /**
     * This method moves Peach.
     */
    @Override
    public void move() {
        super.move();
    }

    /**
     * This method makes Peach to splash and chop graphically
     * when it chops the blade.
     *
     * Changes the current blade to a wooden one.
     */
    @Override
    public void chopped(CS15Blade ownBlade) {
        super.chopped(ownBlade);
        ownBlade.changeWoodenBlade();
    }

    /**
     * This method updates the score controller.
     */
    @Override
    public void updateScore(CS15ScoreController scoreController) {
        scoreController.addToScore(15);
    }
}
