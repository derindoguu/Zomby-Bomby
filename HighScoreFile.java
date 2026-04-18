import java.io.*;
import java.nio.file.*;
import java.util.Properties;

/**
 * The class resposnible for tracking high score.
 */
public final class HighScoreFile {
    private static final Path FILE = Paths.get(
            System.getProperty("user.home"), ".zomby-bomby", "highscore.properties");

    private static final String KEY = "highScore";

    private HighScoreFile() {
    }

    /** 
     * Loads the high score from the properties file.
     * If the file does not exist, this returns 0
     * @return the high score, or 0 if no valid score is stored
     */
    public static int load() {
        Properties p = new Properties();
        if (Files.exists(FILE)) {
            try (InputStream in = Files.newInputStream(FILE)) {
                p.load(in);
            } catch (IOException e) {

            }
        }
        try {
            return Integer.parseInt(p.getProperty(KEY, "0"));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Saves the new highScore.
     * 
     * @param highScore new high score
     */
    public static void save(int highScore) {
        try {
            Files.createDirectories(FILE.getParent());

            Properties p = new Properties();
            p.setProperty(KEY, String.valueOf(highScore));

            Path tmp = Files.createTempFile(FILE.getParent(), "hs-", ".tmp");
            try (OutputStream out = Files.newOutputStream(tmp)) {
                p.store(out, "Zomby Bomby High Score");
            }
            Files.move(tmp, FILE, StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
        }
    }

    /**
     * Determines whether the current score surpasses the high score.
     * 
     * @param score current score
     * @return the largest one of current score and current high score
     */
    public static int submitIfHigher(int score) {
        int current = load();
        if (score > current) {
            save(score);
            return score;
        }
        return current;
    }
}
