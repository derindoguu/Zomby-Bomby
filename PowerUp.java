import javax.swing.ImageIcon;

/**
 * PowerUp class is responsible for the randomly generated power ups.
 * When a zombie touches a power up object it gets the speed of a runner and
 * health of a brute.
 */
public class PowerUp extends Entity {

    /**
     * Constructor of PowerUp class.
     * @param x x-position of power up
     * @param y y-position of power up
     */
    public PowerUp(int x, int y) {
        super(x, y,
                80, 80,
                0,
                new ImageIcon(PowerUp.class.getResource("/assets/powerup.png")).getImage()
        );
    }

}
