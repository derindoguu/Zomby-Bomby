import java.awt.*;
import javax.swing.ImageIcon;

/**
 * Zombie class extends the Entity class and
 * is responsible for all three types of zombies.
 */
public class Zombie extends Entity {
    private Image imageA;
    private Image imageB;
    private int health;

    /**
     * Constructor of Zombie class.
     * @param x x-position of zombie
     * @param y y-position of zombie
     * @param width width of zombie
     * @param height height of zombie
     * @param health health of zombie
     * @param speed speed of zombie
     * @param imageA first image for walking animation
     * @param imageB second image for walking animation
     */
    public Zombie(int x, int y,
            int width, int height,
            int health, int speed, Image imageA,
            Image imageB) {

        super(x, y, width, height, speed, imageA);

        this.health = health;

        this.imageA = imageA;
        this.imageB = imageB;

    }

    /**
     * Alternates between two images to resemble walking animation.
     */
    public void animate() {
        if (super.getImage() == imageA) {
            super.setImage(imageB);
        } else if (super.getImage() == imageB) {
            super.setImage(imageA);
        }
    }

    /**
     * When a zombie gets a power up it is boosted.
     */
    public void boosted() {
        setSpeed(-4);
        setHealth(5);
        setWidth(100);
        setHeight(100);
        imageA = new ImageIcon(Zombie.class.getResource("/assets/boostedA.png")).getImage();
        imageB = new ImageIcon(Zombie.class.getResource("/assets/boostedB.png")).getImage();
        setImage(imageA);
    }

    public void loseHealth() {
        health -= 1;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }
}
