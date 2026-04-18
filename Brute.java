import javax.swing.*;

/**
 * Brute is the zombie type with low speed and high health.
 */
public class Brute extends Zombie {
    /**
     * Constructor of Brute class.
     * 
     * @param x x-position of brute
     * @param y y-position of brute
     */
    public Brute(int x, int y) {
        super(
                x, y,
                100, 100,
                5, -1,
                new ImageIcon(Brute.class.getResource("/assets/bruteA.png")).getImage(),
                new ImageIcon(Brute.class.getResource("/assets/bruteB.png")).getImage());
    }
}