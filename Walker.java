import javax.swing.*;

/**
 * The generic zombie with medium speed and medium health.
 */
public class Walker extends Zombie {

    /**
     * Constructor for Walker class.
     * @param x x-position of walker
     * @param y y-position of walker
     */
    public Walker(int x, int y) {
        super(
            x, y,
            65, 65,
            3, -2,
            new ImageIcon(Walker.class.getResource("/assets/walkerA.png")).getImage(),
            new ImageIcon(Walker.class.getResource("/assets/walkerB.png")).getImage()
        );
    }
}


