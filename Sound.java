import java.net.URL;
import java.nio.file.Paths;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * The class resposnible for setting up sounds.
 * The sounds are improted by Java package sounds
 */
public class Sound {

    Clip clip;
    URL[] soundURL = new URL[30]; // URL array keeps links to different sounds,

    /**
     * Constructor of Sound class.
     */
    public Sound() {
        soundURL[0] = Sound.class.getResource("/assets/GameOver.wav");
        soundURL[1] = Sound.class.getResource("/assets/GameWin.wav");
        soundURL[2] = Sound.class.getResource("/assets/Shoot.wav");
    }

    /**
     * This method gets the audio from the desired file. Any possible
     * exception is handled.
     */
    public void setFile(int i) {
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
        } catch (Exception e) {
        }

    }

    /**
     * This method will be used in GamePanel to playthe audio.
     */
    public void play() {
        clip.start();

    }

    /**
     * If necessary, this method can be used in GamePanel to stop the audio
     * immediately.
     */
    public void stop() {
        clip.stop();

    }
}