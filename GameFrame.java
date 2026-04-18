import java.awt.*;
import javax.swing.*;

/**
 * The main frame of the game.
 */
public class GameFrame extends JFrame {
    
    private CardLayout layout;
    private JPanel mainPanel;
    private MenuPanel menuPanel;
    private GamePanel gamePanel;

    private int tileSize = 26;
    private int rows = 36;
    private int columns = 64;
    private int boardWidth = tileSize * columns;
    private int boardHeight = tileSize * rows;

    /**
     * Constructor for GameFrame class.
     */
    public GameFrame() {
    
        setTitle("Zomby Bomby");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(boardWidth, boardHeight);
        setResizable(false);

        layout = new CardLayout();
        mainPanel = new JPanel(layout);

        menuPanel = new MenuPanel(this);
        mainPanel.add(menuPanel, "Menu");

        add(mainPanel);

        setVisible(true);
    }

    /**
     * Creates a GamePanel, sets focus on and displays it.
     */
    public void startGame() {
        gamePanel = new GamePanel();
        mainPanel.add(gamePanel, "Game");
        layout.show(mainPanel, "Game");
        gamePanel.setFocusable(true);
        gamePanel.requestFocusInWindow();
    }

    /**
     * Displays the pop-up screen for rules.
     */
    public void showRules() {

        Color beige = new Color(231, 213, 179);
        Color brown = new Color(77, 43, 50);

        UIManager.put("OptionPane.background", beige);
        UIManager.put("Panel.background", beige);
        UIManager.put("Button.background", beige);
        UIManager.put("Button.foreground", brown);
        ImageIcon rulesImage = new ImageIcon(getClass().getResource("/assets/rules.png"));
        Image scaled = rulesImage.getImage().getScaledInstance(500, -1, Image.SCALE_SMOOTH);
        rulesImage = new ImageIcon(scaled);

        JLabel imageLabel = new JLabel(rulesImage);

        JOptionPane.showMessageDialog(
            this,
            imageLabel,
            "How To Play",
            JOptionPane.PLAIN_MESSAGE
        );
    
    }

    public static void main(String[] args) {
        new GameFrame();
    }
}