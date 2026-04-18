import javax.swing.*;

/**
 * Class responsible for arrows.
 */
public class Arrow extends Entity {
    /**
     * Constructor of Arrow class.
     * 
     * @param x x-position of arrow
     * @param y y-position of arrow
     */
    public Arrow(int x, int y) {
        super(x, y,
                60, 30, 30,
                new ImageIcon(Arrow.class.getResource("/assets/arrow.png")).getImage());
    }
}