package fruitninja;
import cs15.prj.fruitNinjaSupport.CS15Blade;
import cs15.prj.fruitNinjaSupport.CS15ScoreController;

/**
 * This is the Playable interface. It declares methods to move the items,
 * make them react when they chop with the blade and update the score controller.
 */
public interface Playable {
    public void move();
    public void chopped(CS15Blade blade);
    public void updateScore(CS15ScoreController scoreController);
}
