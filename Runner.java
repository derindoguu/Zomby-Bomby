import javax.swing.*;

public class Runner extends Zombie {
    public Runner(int x, int y) {
        super(
            x, y,
            60, 60,
            1, -4,
            new ImageIcon(Runner.class.getResource("/assets/runnerA.png")).getImage(),
            new ImageIcon(Runner.class.getResource("/assets/runnerB.png")).getImage()
        );
    }
}
