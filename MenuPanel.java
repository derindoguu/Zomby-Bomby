import javax.swing.*;

/**
 * The class responsible for the menu screen.
 */
public class MenuPanel extends JPanel {
    private GameFrame frame;

    /**
     * Constructor for MenuPanel class.
     * @param frame GameFrame object
     */
    public MenuPanel(GameFrame frame) {
        
        this.frame = frame;
        setLayout(null);

        ImageIcon icon = new ImageIcon(getClass().getResource("/assets/menu.png"));
        JLabel background = new JLabel(icon);

        int imgWidth = icon.getIconWidth();
        int imgHeight = icon.getIconHeight();
        int frameWidth = 1550;
        int frameHeight = 936;

        int x = (frameWidth - imgWidth) / 2;
        int y = (frameHeight - imgHeight) / 2;

        background.setBounds(x, y, imgWidth, imgHeight);
        add(background);
       
        
        JLabel title = new JLabel("Zomby Bomby");
        add(title);

        JButton startButton = new JButton("PLAY");
        startButton.setOpaque(false);
        startButton.setContentAreaFilled(false);
        startButton.setBounds(660, 454, 350, 174);
        startButton.setBorderPainted(false);
        add(startButton);

        JButton rulesButton = new JButton("PLAY");
        rulesButton.setOpaque(false);
        rulesButton.setContentAreaFilled(false);
        rulesButton.setBounds(755, 670, 155, 90);
        startButton.setBorderPainted(false);
        add(rulesButton);

        startButton.addActionListener(e -> frame.startGame());
        rulesButton.addActionListener(f -> frame.showRules());
    }
}
