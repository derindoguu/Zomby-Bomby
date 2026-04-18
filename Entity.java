import java.awt.*;

/**
 * The class responsible for every moving entity in the game.
 */
public class Entity {

    private int x;
    private int y;
    private int width;
    private int height;
    private int speed;
    private Image image;
    
    private boolean isActive;

    /**
     * Constructor for entities: arrows and player.
     * 
     * @param x      x-position of entity
     * @param y      y-position of entity
     * @param width  width of entity
     * @param height height of entity
     * @param speed  velocity of entity (pixels / frames)
     * @param image  image of entity
     */
    public Entity(int x, int y, int width, int height, int speed, Image image) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
        this.image = image;
        isActive = true;
    }

    public void update() {
        x += speed;
    }

    public void moveUp() {
        y -= speed;
    }

    public void moveDown() {
        y += speed;
    }


    // getter setter methods for instance variables:

    public void setX(int x) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getWidth() {
        return width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public Image getImage() {
        return image;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

    public boolean getIsActive() {
        return isActive;
    }
}