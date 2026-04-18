import java.awt.*;
import javax.swing.*;

/**
 * The class responsible for the player.
 */
public class Player extends Entity {
    private Image aliveImage;
    private Image deadImage;

    /**
     * Constructor of Player class.
     */
    public Player() {
        super(
                75, 420,
                70, 70,
                32,
                new ImageIcon(Player.class.getResource("/assets/player.png")).getImage());

        aliveImage = new ImageIcon(Player.class.getResource("/assets/player.png")).getImage();
        deadImage = new ImageIcon(Player.class.getResource("/assets/deadPlayer.png")).getImage();
    }

    /**
     * This method is called when a zombie reaches the left side of the play area.
     * It sets the isActive instance to false and sets the displayed image to deadImage
     */
    public void die() {
        setIsActive(false);
        setImage(deadImage);
    }

    /**
     * This method is called when the user restarts the game after game ends.
     */
    public void revive() {
        setY(420);
        setIsActive(true);
        setImage(aliveImage);
    }
}