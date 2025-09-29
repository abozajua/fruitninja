package fruitninja;
import cs15.prj.fruitNinjaSupport.CS15Blade;
import cs15.prj.fruitNinjaSupport.CS15Bomb;
import cs15.prj.fruitNinjaSupport.CS15ScoreController;

/**
 * This is the Bomb class which inherits from CS15Bomb
 * and implements Playable interface.
 */
public class Bomb extends CS15Bomb implements Playable {

    /**
     * The constructor of Bomb.
     *
     * Bomb inherits its superclass constructor.
     */
    public Bomb() {
        super();
    }

    /**
     * This method moves any bomb.
     */
    @Override
    public void move() {
        this.moveBomb();
    }

    /**
     * This method makes any bomb to explode when it chops
     * the blade and reset it.
     */
    @Override
    public void chopped(CS15Blade ownBlade) {
        this.explode();
        ownBlade.resetBlade();
    }

    /**
     * This method updates the score controller.
     */
    @Override
    public void updateScore(CS15ScoreController scoreController) {
        scoreController.addToScore(0);
    }
}
