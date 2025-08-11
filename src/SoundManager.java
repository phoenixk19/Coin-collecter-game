import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundManager {
    public static boolean isMuted = false;
    private static Clip bgMusic;

    public static void playMusic(String path) {
        if (isMuted) return;
        try {
            bgMusic = AudioSystem.getClip();
            bgMusic.open(AudioSystem.getAudioInputStream(new File(path)));
            bgMusic.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopMusic() {
        if (bgMusic != null) bgMusic.stop();
    }

    public static void playSound(String path) {
        if (isMuted) return;
        try {
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File(path)));
            clip.start();
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public static void toggleMute() {
        isMuted = !isMuted;
        if (isMuted) stopMusic();
    }
}
