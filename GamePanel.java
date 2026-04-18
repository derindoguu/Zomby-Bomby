import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

/**
 * The class responsible for running the game.
 */
public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private ArrayList<Zombie> zombieArray;
    private ArrayList<Arrow> arrowArray;
    private ArrayList<PowerUp> powerUpArray;

    private Timer gameLoop;
    private Timer spawnTimer;
    private Timer animateTimer;
    private Timer countdownTimer;
    private Timer powerUpTimer;

    private boolean gameOver = false;
    private boolean gameWin = false;

    private Image backgroundImage;
    private Image gameOverImage;
    private Image gameWinImage;
    private Image currentBackgroundImage;

    private Player player;

    private int tileSize = 26;
    private int rows = 36;
    private int columns = 64;
    private int boardWidth = tileSize * columns;
    private int boardHeight = tileSize * rows;
    private int timeLeft = 60;
    private int score = 0;
    private int highScore = 0;

    private Font arcadeFont;
    private Sound sound = new Sound();

    /**
     * The constructor for class GamePanel, initializes relevant variables.
     */
    public GamePanel() {
        try {
            arcadeFont = Font.createFont(
                    Font.TRUETYPE_FONT,
                    new java.io.File("assets/arcadeFont.ttf")).deriveFont(33f);

        } catch (Exception e) {
            arcadeFont = new Font("Monospaced", Font.BOLD, 24);
        }

        setLayout(null);
        setPreferredSize(new Dimension(boardWidth, boardHeight));

        backgroundImage = 
            new ImageIcon(GamePanel.class.getResource("/assets/background.png")).getImage();
        gameOverImage = 
            new ImageIcon(GamePanel.class.getResource("/assets/gameover.png")).getImage();
        gameWinImage = 
            new ImageIcon(GamePanel.class.getResource("/assets/gamewin.png")).getImage();

        currentBackgroundImage = backgroundImage;

        player = new Player();
        addKeyListener(this);
        setFocusable(true);

        zombieArray = new ArrayList<Zombie>();
        arrowArray = new ArrayList<Arrow>();
        powerUpArray = new ArrayList<PowerUp>();

        gameLoop = new Timer(1000 / 60, this);
        gameLoop.start();

        spawnTimer = new Timer(1000, e -> spawnZombies());
        spawnTimer.start();

        powerUpTimer = new Timer(5000, e -> spawnPowerUp());
        powerUpTimer.start();

        animateTimer = new Timer(350, a -> animateZombie());
        animateTimer.start();

        countdownTimer = new Timer(1000, b -> countdown());
        countdownTimer.start();

        highScore = HighScoreFile.load();

    }

    /**
     * Gets called 60 times per second (60 fps),
     * and calls draw(Graphics g) method.
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    /**
     * Updates the graphics of the game.
     * 
     * @param g Graphics object that is used to execute methods
     */
    public void draw(Graphics g) {

        g.drawImage(currentBackgroundImage, 0, 0, boardWidth, boardHeight, null);

        g.drawImage(player.getImage(), player.getX(), player.getY(),
                player.getWidth(), player.getHeight(), null);

        for (int i = 0; i < zombieArray.size(); i++) {
            Zombie zombie = zombieArray.get(i);
            if (zombie.getIsActive()) {
                g.drawImage(zombie.getImage(), zombie.getX(), zombie.getY(),
                        zombie.getWidth(), zombie.getHeight(),
                        null);
            }
        }
        for (int i = 0; i < arrowArray.size(); i++) {
            Arrow arrow = arrowArray.get(i);
            if (arrow.getIsActive()) {
                g.drawImage(arrow.getImage(), arrow.getX(), arrow.getY(),
                        arrow.getWidth(), arrow.getHeight(), null);
            }
        }

        for (int i = 0; i < powerUpArray.size(); i++) {
            PowerUp powerUp = powerUpArray.get(i);
            if (powerUp.getIsActive()) {
                g.drawImage(powerUp.getImage(), powerUp.getX(), powerUp.getY(),
                        powerUp.getWidth(), powerUp.getHeight(), null);
            }
        }

        Color brown = new Color(77, 43, 50);
        g.setColor(brown);
        g.setFont(arcadeFont);

        if (score < 10) {
            g.drawString("" + score, 1280, 275);
        } else {
            g.drawString("" + score, 1270, 275);
        }
        g.drawString("" + highScore, 1270, 350);

        g.setFont(arcadeFont.deriveFont(55f));

        if (timeLeft >= 10) {
            g.drawString("" + timeLeft, 1257, 710);
        } else {
            g.drawString("" + timeLeft, 1267, 710);
        }
    }

    /**
     * Updates global and instance variables.
     */
    public void move() {

        for (int i = 0; i < zombieArray.size(); i++) {
            Zombie zombie = zombieArray.get(i);
            if (zombie.getIsActive()) {
                zombie.update();
            }
            if (zombie.getX() <= player.getX()) {
                gameOver = true;
            }
        }

        for (int i = 0; i < powerUpArray.size(); i++) {
            PowerUp powerUp = powerUpArray.get(i);
            for (int j = 0; j < zombieArray.size(); j++) {
                Zombie zombie = zombieArray.get(j);
                if (powerUp.getIsActive()
                        && zombie.getIsActive()
                        && detectCollisionPowerUp(zombie, powerUp)) {

                    powerUp.setIsActive(false);
                    zombie.boosted();
                }
            }
        }

        for (int i = 0; i < arrowArray.size(); i++) {
            Arrow arrow = arrowArray.get(i);
            arrow.update();
            for (int j = 0; j < zombieArray.size(); j++) {
                Zombie zombie = zombieArray.get(j);
                if (arrow.getIsActive() && zombie.getIsActive() && detectCollision(zombie, arrow)) {
                    arrow.setIsActive(false);
                    zombie.loseHealth();
                    if (zombie.getHealth() == 0) {
                        score++;
                        zombie.setIsActive(false);
                    }
                }
            }
        }

        while (arrowArray.size() > 0 && (!arrowArray.get(0).getIsActive()
                || arrowArray.get(0).getX() > 40 * tileSize)) {
            arrowArray.remove(0);
        }
    }

    /**
     * Detects if an arrow collides with a zombie.
     * 
     * @param zombie from zombieArray
     * @param arrow  from arrowArray
     * @return true if arrow hits zombie
     */
    public boolean detectCollision(Zombie zombie, Arrow arrow) {

        int zombieX = zombie.getX();
        int zombieY = zombie.getY();

        int zombieWidth = zombie.getWidth();
        int zombieHeight = zombie.getHeight();

        int arrowX = arrow.getX();
        int arrowY = arrow.getY();

        int arrowWidth = arrow.getWidth();
        int arrowHeight = arrow.getHeight();

        return zombieX < arrowX + arrowWidth
                && zombieX + zombieWidth > arrowX
                && zombieY < arrowY + arrowHeight
                && zombieY + zombieHeight > arrowY;
    }

    /**
     * Detects if a zombie touches a power up.
     * 
     * @param zombie  from zombieArray
     * @param powerUp from powerUp array
     * @return true if zombie touches power up
     */
    public boolean detectCollisionPowerUp(Zombie zombie, PowerUp powerUp) {

        int zombieX = zombie.getX();
        int zombieY = zombie.getY();

        int zombieWidth = zombie.getWidth();
        int zombieHeight = zombie.getHeight();

        int powerUpX = powerUp.getX();
        int powerUpY = powerUp.getY();

        int powerUpWidth = powerUp.getWidth();
        int powerUpHeight = powerUp.getHeight();

        return zombieX < powerUpX + powerUpWidth
                && zombieX + zombieWidth > powerUpX
                && zombieY < powerUpY + powerUpHeight
                && zombieY + zombieHeight > powerUpY;
    }

    /**
     * Updates timeLeft every second.
     */
    public void countdown() {
        timeLeft--;
        if (timeLeft == 0) {
            gameWin = true;
        }
    }

    /**
     * Calls the animate() method of class Zombie, for every zombie in the
     * zombieArray.
     */
    public void animateZombie() {
        for (int i = 0; i < zombieArray.size(); i++) {
            Zombie zombie = zombieArray.get(i);
            if (zombie.getIsActive()) {
                zombie.animate();
            }
        }
    }

    /**
     * Calls spawnZombies() method at random periods of time between 500 and 2500
     * miliseconds,
     * and starts the spawnTimer again by calling itself.
     */
    public void startNextSpawn() {

        Random random = new Random();

        int delay = 500 + random.nextInt(2000);

        spawnTimer = new Timer(delay, e -> {
            spawnZombies();
            startNextSpawn();
        });

        spawnTimer.setRepeats(false);
        spawnTimer.start();
    }

    /**
     * Randomly spawns one of the three zombie types at random y-positions in the
     * playing area.
     */
    public void spawnZombies() {

        Random random = new Random();

        int randomZombieType = random.nextInt(3);
        int randomYPosition = (int) (Math.random() * (24 * tileSize + 1 - 100) + (6 * tileSize));

        if (randomZombieType == 0) {
            zombieArray.add(new Walker(40 * tileSize - 60, randomYPosition));
        } else if (randomZombieType == 1) {
            zombieArray.add(new Runner(40 * tileSize - 60, randomYPosition));
        } else {
            zombieArray.add(new Brute(40 * tileSize - 90, randomYPosition));
        }
    }

    /**
     * Calls spawnPowerUp() method at random periods of time between 4000 and 9000
     * miliseconds,
     * and starts the spawnTimer again by calling itself.
     */
    public void startNextPowerUpSpawn() {

        Random random = new Random();

        int delay = 4000 + random.nextInt(5000);

        powerUpTimer = new Timer(delay, e -> {
            spawnPowerUp();
            startNextPowerUpSpawn();
        });

        powerUpTimer.setRepeats(false);
        powerUpTimer.start();
    }

    /**
     * Randomly spawns a power up at random x and y-positions in the
     * playing area.
     */
    public void spawnPowerUp() {

        int randomYPosition = (int) (Math.random() * (22 * tileSize + 1) + (6 * tileSize));
        int randomXPosition = (int) (Math.random() * (12 * tileSize + 1) + (24 * tileSize));

        powerUpArray.add(new PowerUp(randomXPosition, randomYPosition));

    }

    /**
     * Stops all timers (is also used to pause game).
     */
    public void stopTimers() {
        gameLoop.stop();
        spawnTimer.stop();
        animateTimer.stop();
        countdownTimer.stop();
    }

    /**
     * Starts all timers (is also used to resume game).
     */
    public void startTimers() {
        gameLoop.start();
        spawnTimer.start();
        animateTimer.start();
        countdownTimer.start();
    }

    /**
     * Clears all arrays to reset the game.
     */
    public void clearArrays() {
        arrowArray.clear();
        zombieArray.clear();
        powerUpArray.clear();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver || gameWin) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                player.revive();
                currentBackgroundImage = backgroundImage;
                gameOver = false;
                gameWin = false;
                timeLeft = 60;
                score = 0;
                startTimers();
            }

            if (score > highScore) {
                highScore = score;
                HighScoreFile.save(highScore);
            }
        }

        if (e.getKeyCode() == KeyEvent.VK_P) {
            stopTimers();
        }

        if (e.getKeyCode() == KeyEvent.VK_R) {
            startTimers();
        }

        if (e.getKeyCode() == KeyEvent.VK_UP
                && (player.getY() - player.getSpeed()) >= 6 * tileSize) {
            player.moveUp();
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN
                && (player.getY() + player.getHeight() + player.getSpeed()) <= 30 * tileSize) {
            player.moveDown();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            Arrow arrow = new Arrow(player.getX(), player.getY() + player.getHeight() / 3);
            arrowArray.add(arrow);
            sound.setFile(2);
            sound.play();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if (gameOver) {
            player.die();
            currentBackgroundImage = gameOverImage;
            sound.setFile(0);
            sound.play();
        } else if (gameWin) {
            currentBackgroundImage = gameWinImage;
            sound.setFile(1);
            sound.play();
        }
        if (gameOver || gameWin) {
            clearArrays();
            stopTimers();
        }
    }

}
